package com.example.tasktide.service;

import java.util.List;

import com.example.tasktide.dto.SprintDTO;
import com.example.tasktide.entity.Sprint;

public interface SprintService {

    SprintDTO saveSprint(Sprint sprint);

    List<SprintDTO> getAllSprints();

    SprintDTO getSprintById(Long id);

    SprintDTO updateSprint(Long id, Sprint sprint);

    void deleteSprint(Long id);
}