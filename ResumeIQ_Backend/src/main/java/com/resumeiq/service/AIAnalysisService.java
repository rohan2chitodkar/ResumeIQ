package com.resumeiq.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.resumeiq.dto.AnalysisResult;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.*;

@Service
public class AIAnalysisService {

    @Value("${groq.api.key}")
    private String apiKey;

    @Value("${groq.model:llama3-8b-8192}")
    private String model;

    private final RestTemplate restTemplate = new RestTemplate();
    private final ObjectMapper mapper = new ObjectMapper();

    public AnalysisResult analyze(String resumeText, String jobDescription) {
        String prompt = buildPrompt(resumeText, jobDescription);

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.setBearerAuth(apiKey);

        Map<String, Object> body = Map.of(
            "model", model,
            "messages", List.of(
                Map.of(
                    "role", "system",
                    "content", "You are ResumeIQ, a professional AI resume analyzer. "
                             + "Always respond with valid JSON only. "
                             + "No markdown, no code blocks, no extra text."
                ),
                Map.of(
                    "role", "user",
                    "content", prompt
                )
            ),
            "max_tokens", 1024,
            "temperature", 0.3
        );

        try {
            ResponseEntity<String> response = restTemplate.postForEntity(
                "https://api.groq.com/openai/v1/chat/completions",
                new HttpEntity<>(body, headers),
                String.class
            );
            return parseResponse(response.getBody());
        } catch (Exception e) {
            throw new RuntimeException("ResumeIQ AI analysis failed: " + e.getMessage(), e);
        }
    }

    private String buildPrompt(String resumeText, String jobDescription) {
        return "Analyze the resume below against the job description.\n\n"
             + "Return ONLY a valid JSON object with this exact structure:\n"
             + "{\n"
             + "  \"matchScore\": <integer 0-100>,\n"
             + "  \"feedback\": \"<overall feedback in 2-3 sentences>\",\n"
             + "  \"skillGaps\": [\"<gap1>\", \"<gap2>\", \"<gap3>\"],\n"
             + "  \"suggestions\": [\"<suggestion1>\", \"<suggestion2>\", \"<suggestion3>\"]\n"
             + "}\n\n"
             + "RESUME:\n" + resumeText + "\n\n"
             + "JOB DESCRIPTION:\n" + jobDescription;
    }

    private AnalysisResult parseResponse(String responseBody) throws Exception {
        JsonNode root = mapper.readTree(responseBody);

        // Groq response path: choices[0].message.content
        String text = root.at("/choices/0/message/content").asText();

        // Strip any accidental markdown fences
        text = text.replaceAll("```json", "")
                   .replaceAll("```", "")
                   .trim();

        JsonNode parsed = mapper.readTree(text);

        AnalysisResult result = new AnalysisResult();
        result.setMatchScore(parsed.get("matchScore").asInt());
        result.setFeedback(parsed.get("feedback").asText());

        List<String> gaps = new ArrayList<>();
        parsed.get("skillGaps").forEach(n -> gaps.add(n.asText()));
        result.setSkillGaps(gaps);

        List<String> suggestions = new ArrayList<>();
        parsed.get("suggestions").forEach(n -> suggestions.add(n.asText()));
        result.setSuggestions(suggestions);

        return result;
    }
}