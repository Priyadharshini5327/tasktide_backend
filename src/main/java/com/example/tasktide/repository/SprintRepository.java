package com.example.tasktide.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.tasktide.entity.Sprint;

public interface SprintRepository  extends JpaRepository<Sprint,Long>{

    
} 