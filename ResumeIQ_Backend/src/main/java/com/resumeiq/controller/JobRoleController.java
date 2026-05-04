package com.resumeiq.controller;

import com.resumeiq.dto.JobRoleRequest;
import com.resumeiq.entity.JobRole;
import com.resumeiq.repository.JobRoleRepository;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/job-roles")
public class JobRoleController {

    private final JobRoleRepository jobRoleRepository;

    public JobRoleController(JobRoleRepository jobRoleRepository) {
        this.jobRoleRepository = jobRoleRepository;
    }

    @GetMapping
    public ResponseEntity<List<JobRole>> getAll() {
        return ResponseEntity.ok(jobRoleRepository.findAll());
    }

    @PostMapping
    public ResponseEntity<JobRole> create(@Valid @RequestBody JobRoleRequest request) {
        JobRole role = JobRole.builder()
                .title(request.getTitle())
                .description(request.getDescription())
                .build();
        return ResponseEntity.ok(jobRoleRepository.save(role));
    }
}
