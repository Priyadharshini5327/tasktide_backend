package com.example.tasktide.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.tasktide.entity.Project;

public interface ProjectRepository extends JpaRepository<Project,Long> {
    
}
