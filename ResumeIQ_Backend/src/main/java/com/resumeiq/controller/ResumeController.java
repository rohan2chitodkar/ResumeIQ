package com.resumeiq.controller;

import com.resumeiq.dto.AnalysisResult;
import com.resumeiq.service.ResumeService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/resumes")
public class ResumeController {

    private final ResumeService resumeService;

    public ResumeController(ResumeService resumeService) {
        this.resumeService = resumeService;
    }

    @PostMapping("/analyze")
    public ResponseEntity<AnalysisResult> analyze(
            @RequestParam("file") MultipartFile file,
            @RequestParam("jobDescription") String jobDescription,
            @AuthenticationPrincipal UserDetails userDetails) throws Exception {
        return ResponseEntity.ok(
            resumeService.analyzeResume(file, jobDescription, userDetails.getUsername())
        );
    }

    @GetMapping("/history")
    public ResponseEntity<List<AnalysisResult>> history(
            @AuthenticationPrincipal UserDetails userDetails) throws Exception {
        return ResponseEntity.ok(resumeService.getHistory(userDetails.getUsername()));
    }
}
