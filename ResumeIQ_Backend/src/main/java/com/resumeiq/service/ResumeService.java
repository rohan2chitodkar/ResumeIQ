package com.resumeiq.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.resumeiq.dto.AnalysisResult;
import com.resumeiq.entity.*;
import com.resumeiq.repository.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.*;
import java.nio.file.*;
import java.time.format.DateTimeFormatter;
import java.util.*;

@Service
public class ResumeService {

    private final ResumeRepository resumeRepository;
    private final AnalysisRepository analysisRepository;
    private final UserRepository userRepository;
    private final ResumeParserService parserService;
    private final AIAnalysisService aiService;
    private final ObjectMapper objectMapper = new ObjectMapper();

    @Value("${app.upload.dir:uploads}")
    private String uploadDir;

    public ResumeService(ResumeRepository resumeRepository,
                         AnalysisRepository analysisRepository,
                         UserRepository userRepository,
                         ResumeParserService parserService,
                         AIAnalysisService aiService) {
        this.resumeRepository = resumeRepository;
        this.analysisRepository = analysisRepository;
        this.userRepository = userRepository;
        this.parserService = parserService;
        this.aiService = aiService;
    }

    public AnalysisResult analyzeResume(MultipartFile file, String jobDescription, String userEmail) throws IOException {
        User user = userRepository.findByEmail(userEmail)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Path uploadPath = Paths.get(uploadDir);
        Files.createDirectories(uploadPath);
        String storedFilename = UUID.randomUUID() + "_" + file.getOriginalFilename();
        Path filePath = uploadPath.resolve(storedFilename);
        Files.copy(file.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);

        String rawText = parserService.parse(file);

        Resume resume = Resume.builder()
                .user(user)
                .filename(file.getOriginalFilename())
                .filePath(filePath.toString())
                .rawText(rawText)
                .build();
        resumeRepository.save(resume);

        AnalysisResult aiResult = aiService.analyze(rawText, jobDescription);

        Analysis analysis = Analysis.builder()
                .resume(resume)
                .jobDescription(jobDescription)
                .matchScore(aiResult.getMatchScore())
                .feedback(aiResult.getFeedback())
                .skillGapsJson(objectMapper.writeValueAsString(aiResult.getSkillGaps()))
                .suggestionsJson(objectMapper.writeValueAsString(aiResult.getSuggestions()))
                .build();
        analysisRepository.save(analysis);

        aiResult.setAnalysisId(analysis.getId());
        aiResult.setResumeId(resume.getId());
        aiResult.setFilename(resume.getFilename());
        aiResult.setCreatedAt(analysis.getCreatedAt().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME));
        return aiResult;
    }

    public List<AnalysisResult> getHistory(String userEmail) throws Exception {
        User user = userRepository.findByEmail(userEmail)
                .orElseThrow(() -> new RuntimeException("User not found"));

        List<Analysis> analyses = analysisRepository.findByResume_UserOrderByCreatedAtDesc(user);
        List<AnalysisResult> results = new ArrayList<>();

        for (Analysis a : analyses) {
            AnalysisResult r = new AnalysisResult();
            r.setAnalysisId(a.getId());
            r.setResumeId(a.getResume().getId());
            r.setFilename(a.getResume().getFilename());
            r.setMatchScore(a.getMatchScore());
            r.setFeedback(a.getFeedback());
            r.setSkillGaps(objectMapper.readValue(a.getSkillGapsJson(),
                    objectMapper.getTypeFactory().constructCollectionType(List.class, String.class)));
            r.setSuggestions(objectMapper.readValue(a.getSuggestionsJson(),
                    objectMapper.getTypeFactory().constructCollectionType(List.class, String.class)));
            r.setCreatedAt(a.getCreatedAt().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME));
            results.add(r);
        }
        return results;
    }
}
