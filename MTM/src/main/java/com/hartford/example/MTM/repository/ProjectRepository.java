package com.hartford.example.MTM.repository;

import com.hartford.example.MTM.entity.Project;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProjectRepository extends JpaRepository<Project,Long> {
}
