package com.resumeiq.repository;

import com.resumeiq.entity.Analysis;
import com.resumeiq.entity.Resume;
import com.resumeiq.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.UUID;

public interface AnalysisRepository extends JpaRepository<Analysis, UUID> {
    List<Analysis> findByResumeOrderByCreatedAtDesc(Resume resume);
    List<Analysis> findByResume_UserOrderByCreatedAtDesc(User user);
}
