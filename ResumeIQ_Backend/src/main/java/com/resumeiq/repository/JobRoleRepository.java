package com.resumeiq.repository;

import com.resumeiq.entity.JobRole;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.UUID;

public interface JobRoleRepository extends JpaRepository<JobRole, UUID> {
}
