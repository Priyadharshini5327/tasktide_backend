package com.example.tasktide.service;

import java.util.List;

import com.example.tasktide.dto.ProjectDTO;
import com.example.tasktide.entity.Project;

public interface ProjectService {

    ProjectDTO saveProject(Project project);

    List<ProjectDTO> getAllProjects();

    ProjectDTO getProjectById(Long id);

    ProjectDTO updateProject(Long id, Project project);

    void deleteProject(Long id);

}