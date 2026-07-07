package com.example.tasktide.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.tasktide.entity.Team;

@Repository
public interface TeamRepository extends JpaRepository<Team,Long> {

}