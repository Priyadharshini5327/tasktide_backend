package com.example.tasktide.service;

import java.util.List;

import com.example.tasktide.dto.TeamDTO;
import com.example.tasktide.entity.Team;

public interface TeamService {

    TeamDTO saveTeam(Team team);

    List<TeamDTO> getAllTeams();

    TeamDTO getTeamById(Long id);

    TeamDTO updateTeam(Long id, Team team);

    void deleteTeam(Long id);
}