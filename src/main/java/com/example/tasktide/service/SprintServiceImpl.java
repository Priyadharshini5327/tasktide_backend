package com.example.tasktide.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.tasktide.dto.SprintDTO;
import com.example.tasktide.entity.Sprint;
import com.example.tasktide.exception.ResourceNotFoundException;
import com.example.tasktide.repository.SprintRepository;

@Service
public class SprintServiceImpl implements SprintService {

    @Autowired
    private SprintRepository sprintRepository;

    @Override
    public SprintDTO saveSprint(Sprint sprint) {

        Sprint savedSprint = sprintRepository.save(sprint);

        return convertToDTO(savedSprint);
    }

    @Override
    public List<SprintDTO> getAllSprints() {

        return sprintRepository.findAll()
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public SprintDTO getSprintById(Long id) {

        Sprint sprint = sprintRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Sprint Not Found"));

        return convertToDTO(sprint);
    }

    @Override
    public SprintDTO updateSprint(Long id, Sprint sprint) {

        Sprint existingSprint = sprintRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Sprint Not Found"));

        existingSprint.setName(sprint.getName());
        existingSprint.setGoal(sprint.getGoal());
        existingSprint.setStartDate(sprint.getStartDate());
        existingSprint.setEndDate(sprint.getEndDate());
        existingSprint.setProject(sprint.getProject());

        Sprint updatedSprint = sprintRepository.save(existingSprint);

        return convertToDTO(updatedSprint);
    }

    @Override
    public void deleteSprint(Long id) {

        Sprint sprint = sprintRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Sprint Not Found"));

        sprintRepository.delete(sprint);
    }

    private SprintDTO convertToDTO(Sprint sprint) {

        SprintDTO dto = new SprintDTO();

        dto.setId(sprint.getId());
        dto.setName(sprint.getName());
        dto.setGoal(sprint.getGoal());
        dto.setStartDate(sprint.getStartDate());
        dto.setEndDate(sprint.getEndDate());

        if (sprint.getProject() != null) {
            dto.setProjectId(sprint.getProject().getId());
        }

        return dto;
    }
}