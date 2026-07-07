package com.example.tasktide.service;

import java.util.List;

import com.example.tasktide.dto.CommentDTO;
import com.example.tasktide.entity.Comment;

public interface CommentService {

    CommentDTO saveComment(Comment comment);

    List<CommentDTO> getAllComments();

    CommentDTO getCommentById(Long id);

    CommentDTO updateComment(Long id, Comment comment);

    void deleteComment(Long id);
}
