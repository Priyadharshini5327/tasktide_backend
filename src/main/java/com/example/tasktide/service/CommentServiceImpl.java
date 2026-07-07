package com.example.tasktide.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.tasktide.dto.CommentDTO;
import com.example.tasktide.entity.Comment;
import com.example.tasktide.exception.ResourceNotFoundException;
import com.example.tasktide.repository.CommentRepository;

@Service
public class CommentServiceImpl implements CommentService {

    @Autowired
    private CommentRepository commentRepository;

    @Override
    public CommentDTO saveComment(Comment comment) {

        Comment savedComment = commentRepository.save(comment);

        return convertToDTO(savedComment);
    }

    @Override
    public List<CommentDTO> getAllComments() {

        return commentRepository.findAll()
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public CommentDTO getCommentById(Long id) {

        Comment comment = commentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Comment not found"));

        return convertToDTO(comment);
    }

    @Override
    public CommentDTO updateComment(Long id, Comment comment) {

        Comment existingComment = commentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Comment not found"));

        existingComment.setMessage(comment.getMessage());
        existingComment.setTask(comment.getTask());

        Comment updatedComment = commentRepository.save(existingComment);

        return convertToDTO(updatedComment);
    }

    @Override
    public void deleteComment(Long id) {

        Comment comment = commentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Comment not found"));

        commentRepository.delete(comment);
    }

    private CommentDTO convertToDTO(Comment comment) {

        CommentDTO dto = new CommentDTO();

        dto.setId(comment.getId());
        dto.setMessage(comment.getMessage());

        if (comment.getTask() != null) {
            dto.setTaskId(comment.getTask().getId());
        }

        return dto;
    }
}