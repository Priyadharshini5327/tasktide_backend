package com.example.tasktide.service;

import java.util.List;

import com.example.tasktide.dto.TaskDTO;
import com.example.tasktide.entity.Task;

public interface TaskService {

    TaskDTO saveTask(Task task);

    List<TaskDTO> getAllTasks();

    TaskDTO getTaskById(Long id);

    TaskDTO updateTask(Long id, Task task);

    void deleteTask(Long id);
}