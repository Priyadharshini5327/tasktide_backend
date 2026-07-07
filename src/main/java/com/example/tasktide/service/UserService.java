package com.example.tasktide.service;

import java.util.List;

import com.example.tasktide.dto.UserDTO;
import com.example.tasktide.entity.User;

public interface UserService {

    UserDTO saveUser(User user);

    List<UserDTO> getAllUsers();

    UserDTO getUserById(Long id);

    UserDTO updateUser(Long id, User user);

    void deleteUser(Long id);

   
    
} 
