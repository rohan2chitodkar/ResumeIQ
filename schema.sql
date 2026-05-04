-- ResumeIQ Database Schema for MySQL
-- Run this in MySQL Workbench or terminal

CREATE DATABASE IF NOT EXISTS resumeiq
  CHARACTER SET utf8mb4
  COLLATE utf8mb4_unicode_ci;

USE resumeiq;

CREATE TABLE IF NOT EXISTS users (
    id         VARCHAR(36)  PRIMARY KEY,
    email      VARCHAR(255) UNIQUE NOT NULL,
    password   VARCHAR(255) NOT NULL,
    full_name  VARCHAR(255) NOT NULL,
    created_at DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS resumes (
    id          VARCHAR(36)  PRIMARY KEY,
    user_id     VARCHAR(36)  NOT NULL,
    filename    VARCHAR(255) NOT NULL,
    file_path   TEXT,
    raw_text    LONGTEXT,
    uploaded_at DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS job_roles (
    id          VARCHAR(36)  PRIMARY KEY,
    title       VARCHAR(255) NOT NULL,
    description LONGTEXT     NOT NULL
);

CREATE TABLE IF NOT EXISTS analyses (
    id               VARCHAR(36) PRIMARY KEY,
    resume_id        VARCHAR(36) NOT NULL,
    job_description  LONGTEXT,
    match_score      INT CHECK (match_score BETWEEN 0 AND 100),
    feedback         LONGTEXT,
    skill_gaps_json  LONGTEXT,
    suggestions_json LONGTEXT,
    created_at       DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (resume_id) REFERENCES resumes(id) ON DELETE CASCADE
);

-- Sample job roles
INSERT INTO job_roles (id, title, description) VALUES
(UUID(), 'Software Engineer', 'Develop and maintain software. Java or Python required. REST APIs, databases, cloud services preferred.'),
(UUID(), 'Frontend Developer', 'Build responsive UIs using React or Vue. CSS/HTML skills required. State management experience preferred.'),
(UUID(), 'Data Scientist', 'Analyze datasets and build ML models. Python, pandas, scikit-learn required. SQL experience needed.'),
(UUID(), 'DevOps Engineer', 'Manage CI/CD pipelines, AWS/GCP/Azure, Docker, Kubernetes. Shell scripting skills required.');
