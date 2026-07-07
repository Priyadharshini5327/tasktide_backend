package com.example.tasktide.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.tasktide.dto.SprintDTO;
import com.example.tasktide.entity.Sprint;
import com.example.tasktide.service.SprintService;

@RestController
@RequestMapping("/sprints")
public class SprintController {

    @Autowired
    private SprintService sprintService;

    @PostMapping
    public SprintDTO saveSprint(@RequestBody Sprint sprint) {

        return sprintService.saveSprint(sprint);
    }

    @GetMapping
    public List<SprintDTO> getAllSprints() {

        return sprintService.getAllSprints();
    }

    @GetMapping("/{id}")
    public SprintDTO getSprintById(@PathVariable Long id) {

        return sprintService.getSprintById(id);
    }

    @PutMapping("/{id}")
    public SprintDTO updateSprint(@PathVariable Long id,
                                  @RequestBody Sprint sprint) {

        return sprintService.updateSprint(id, sprint);
    }

    @DeleteMapping("/{id}")
    public String deleteSprint(@PathVariable Long id) {

        sprintService.deleteSprint(id);

        return "Sprint Deleted Successfully";
    }
}