package com.resumeiq.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "analyses")
public class Analysis {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "resume_id", nullable = false)
    private Resume resume;

    @Column(columnDefinition = "TEXT")
    private String jobDescription;

    private Integer matchScore;

    @Column(columnDefinition = "TEXT")
    private String feedback;

    @Column(columnDefinition = "TEXT")
    private String skillGapsJson;

    @Column(columnDefinition = "TEXT")
    private String suggestionsJson;

    private LocalDateTime createdAt = LocalDateTime.now();

    public Analysis() {}

    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }

    public Resume getResume() { return resume; }
    public void setResume(Resume resume) { this.resume = resume; }

    public String getJobDescription() { return jobDescription; }
    public void setJobDescription(String jobDescription) { this.jobDescription = jobDescription; }

    public Integer getMatchScore() { return matchScore; }
    public void setMatchScore(Integer matchScore) { this.matchScore = matchScore; }

    public String getFeedback() { return feedback; }
    public void setFeedback(String feedback) { this.feedback = feedback; }

    public String getSkillGapsJson() { return skillGapsJson; }
    public void setSkillGapsJson(String skillGapsJson) { this.skillGapsJson = skillGapsJson; }

    public String getSuggestionsJson() { return suggestionsJson; }
    public void setSuggestionsJson(String suggestionsJson) { this.suggestionsJson = suggestionsJson; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private UUID id;
        private Resume resume;
        private String jobDescription;
        private Integer matchScore;
        private String feedback;
        private String skillGapsJson;
        private String suggestionsJson;
        private LocalDateTime createdAt = LocalDateTime.now();

        public Builder id(UUID id) { this.id = id; return this; }
        public Builder resume(Resume resume) { this.resume = resume; return this; }
        public Builder jobDescription(String jobDescription) { this.jobDescription = jobDescription; return this; }
        public Builder matchScore(Integer matchScore) { this.matchScore = matchScore; return this; }
        public Builder feedback(String feedback) { this.feedback = feedback; return this; }
        public Builder skillGapsJson(String skillGapsJson) { this.skillGapsJson = skillGapsJson; return this; }
        public Builder suggestionsJson(String suggestionsJson) { this.suggestionsJson = suggestionsJson; return this; }
        public Builder createdAt(LocalDateTime createdAt) { this.createdAt = createdAt; return this; }

        public Analysis build() {
            Analysis a = new Analysis();
            a.id = this.id;
            a.resume = this.resume;
            a.jobDescription = this.jobDescription;
            a.matchScore = this.matchScore;
            a.feedback = this.feedback;
            a.skillGapsJson = this.skillGapsJson;
            a.suggestionsJson = this.suggestionsJson;
            a.createdAt = this.createdAt;
            return a;
        }
    }
}
