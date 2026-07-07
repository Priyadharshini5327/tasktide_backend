package com.example.tasktide.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.tasktide.dto.TeamDTO;
import com.example.tasktide.entity.Team;
import com.example.tasktide.service.TeamService;

@RestController
@RequestMapping("/teams")
public class TeamController {

    @Autowired
    private TeamService teamService;

    @PostMapping
    public TeamDTO saveTeam(@RequestBody Team team) {

        return teamService.saveTeam(team);
    }

    @GetMapping
    public List<TeamDTO> getAllTeams() {

        return teamService.getAllTeams();
    }

    @GetMapping("/{id}")
    public TeamDTO getTeamById(@PathVariable Long id) {

        return teamService.getTeamById(id);
    }

    @PutMapping("/{id}")
    public TeamDTO updateTeam(@PathVariable Long id,
                              @RequestBody Team team) {

        return teamService.updateTeam(id, team);
    }

    @DeleteMapping("/{id}")
    public String deleteTeam(@PathVariable Long id) {

        teamService.deleteTeam(id);

        return "Team Deleted Successfully";
    }
}