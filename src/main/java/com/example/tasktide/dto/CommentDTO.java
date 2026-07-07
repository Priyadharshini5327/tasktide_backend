package com.example.tasktide.dto;

public class CommentDTO {

    private Long id;
    private String message;
    private Long taskId;

    public CommentDTO() {
    }

    public CommentDTO(Long id, String message, Long taskId) {
        this.id = id;
        this.message = message;
        this.taskId = taskId;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public Long getTaskId() {
        return taskId;
    }

    public void setTaskId(Long taskId) {
        this.taskId = taskId;
    }
}