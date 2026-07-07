package com.example.tasktide.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.tasktide.dto.TaskDTO;
import com.example.tasktide.entity.Task;
import com.example.tasktide.exception.ResourceNotFoundException;
import com.example.tasktide.repository.TaskRepository;

@Service
public class TaskServiceImpl implements TaskService {

    @Autowired
    private TaskRepository taskRepository;

    @Override
    public TaskDTO saveTask(Task task) {

        Task savedTask = taskRepository.save(task);

        return convertToDTO(savedTask);
    }

    @Override
    public List<TaskDTO> getAllTasks() {

        return taskRepository.findAll()
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public TaskDTO getTaskById(Long id) {

        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Task Not Found"));

        return convertToDTO(task);
    }

    @Override
    public TaskDTO updateTask(Long id, Task task) {

        Task existingTask = taskRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Task Not Found"));

        existingTask.setTitle(task.getTitle());
        existingTask.setDescription(task.getDescription());
        existingTask.setStatus(task.getStatus());
        existingTask.setSprint(task.getSprint());

        Task updatedTask = taskRepository.save(existingTask);

        return convertToDTO(updatedTask);
    }

    @Override
    public void deleteTask(Long id) {

        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Task Not Found"));

        taskRepository.delete(task);
    }

    private TaskDTO convertToDTO(Task task) {

        TaskDTO dto = new TaskDTO();

        dto.setId(task.getId());
        dto.setTitle(task.getTitle());
        dto.setDescription(task.getDescription());
        dto.setStatus(task.getStatus());

        if (task.getSprint() != null) {
            dto.setSprintId(task.getSprint().getId());
        }

        return dto;
    }
}