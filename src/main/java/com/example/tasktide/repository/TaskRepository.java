package com.example.tasktide.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.tasktide.entity.Task;

public interface TaskRepository extends JpaRepository<Task,Long> {

    
}
