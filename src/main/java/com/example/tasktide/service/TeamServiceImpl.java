package com.example.tasktide.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.tasktide.dto.TeamDTO;
import com.example.tasktide.entity.Team;
import com.example.tasktide.exception.ResourceNotFoundException;
import com.example.tasktide.repository.TeamRepository;

@Service
public class TeamServiceImpl implements TeamService {

    @Autowired
    private TeamRepository teamRepository;

    @Override
    public TeamDTO saveTeam(Team team) {

        Team savedTeam = teamRepository.save(team);

        return convertToDTO(savedTeam);
    }

    @Override
    public List<TeamDTO> getAllTeams() {

        return teamRepository.findAll()
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public TeamDTO getTeamById(Long id) {

        Team team = teamRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Team not found"));

        return convertToDTO(team);
    }

    @Override
    public TeamDTO updateTeam(Long id, Team team) {

        Team existingTeam = teamRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Team not found"));

        existingTeam.setName(team.getName());
        existingTeam.setDescription(team.getDescription());

        Team updatedTeam = teamRepository.save(existingTeam);

        return convertToDTO(updatedTeam);
    }

    @Override
    public void deleteTeam(Long id) {

        Team team = teamRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Team not found"));

        teamRepository.delete(team);
    }

    private TeamDTO convertToDTO(Team team) {

        TeamDTO dto = new TeamDTO();

        dto.setId(team.getId());
        dto.setName(team.getName());
        dto.setDescription(team.getDescription());

        return dto;
    }
}