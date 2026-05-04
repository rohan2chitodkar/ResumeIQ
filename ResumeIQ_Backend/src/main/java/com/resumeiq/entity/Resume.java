package com.resumeiq.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "resumes")
public class Resume {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(nullable = false)
    private String filename;

    private String filePath;

    @Column(columnDefinition = "TEXT")
    private String rawText;

    private LocalDateTime uploadedAt = LocalDateTime.now();

    public Resume() {}

    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }

    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }

    public String getFilename() { return filename; }
    public void setFilename(String filename) { this.filename = filename; }

    public String getFilePath() { return filePath; }
    public void setFilePath(String filePath) { this.filePath = filePath; }

    public String getRawText() { return rawText; }
    public void setRawText(String rawText) { this.rawText = rawText; }

    public LocalDateTime getUploadedAt() { return uploadedAt; }
    public void setUploadedAt(LocalDateTime uploadedAt) { this.uploadedAt = uploadedAt; }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private UUID id;
        private User user;
        private String filename;
        private String filePath;
        private String rawText;
        private LocalDateTime uploadedAt = LocalDateTime.now();

        public Builder id(UUID id) { this.id = id; return this; }
        public Builder user(User user) { this.user = user; return this; }
        public Builder filename(String filename) { this.filename = filename; return this; }
        public Builder filePath(String filePath) { this.filePath = filePath; return this; }
        public Builder rawText(String rawText) { this.rawText = rawText; return this; }
        public Builder uploadedAt(LocalDateTime uploadedAt) { this.uploadedAt = uploadedAt; return this; }

        public Resume build() {
            Resume r = new Resume();
            r.id = this.id;
            r.user = this.user;
            r.filename = this.filename;
            r.filePath = this.filePath;
            r.rawText = this.rawText;
            r.uploadedAt = this.uploadedAt;
            return r;
        }
    }
}
