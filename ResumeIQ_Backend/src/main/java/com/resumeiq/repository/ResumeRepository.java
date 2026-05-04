package com.resumeiq.repository;

import com.resumeiq.entity.Resume;
import com.resumeiq.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.UUID;

public interface ResumeRepository extends JpaRepository<Resume, UUID> {
    List<Resume> findByUserOrderByUploadedAtDesc(User user);
}
