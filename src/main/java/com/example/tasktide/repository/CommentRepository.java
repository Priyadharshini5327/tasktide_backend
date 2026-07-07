package com.example.tasktide.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.tasktide.entity.Comment;

public interface CommentRepository extends JpaRepository<Comment,Long> {

    
}