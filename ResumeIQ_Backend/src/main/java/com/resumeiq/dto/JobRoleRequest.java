package com.resumeiq.dto;

import jakarta.validation.constraints.NotBlank;

public class JobRoleRequest {

    @NotBlank
    private String title;

    @NotBlank
    private String description;

    public JobRoleRequest() {}

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}
