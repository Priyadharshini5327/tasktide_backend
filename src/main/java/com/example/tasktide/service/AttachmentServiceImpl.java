package com.example.tasktide.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.tasktide.dto.AttachmentDTO;
import com.example.tasktide.entity.Attachment;
import com.example.tasktide.exception.ResourceNotFoundException;
import com.example.tasktide.repository.AttachmentRepository;

@Service
public class AttachmentServiceImpl implements AttachmentService {

    @Autowired
    private AttachmentRepository attachmentRepository;

    @Override
    public AttachmentDTO saveAttachment(Attachment attachment) {

        Attachment savedAttachment = attachmentRepository.save(attachment);

        return convertToDTO(savedAttachment);
    }

    @Override
    public List<AttachmentDTO> getAllAttachments() {

        return attachmentRepository.findAll()
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public AttachmentDTO getAttachmentById(Long id) {

        Attachment attachment = attachmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Attachment not found"));

        return convertToDTO(attachment);
    }

    @Override
    public AttachmentDTO updateAttachment(Long id, Attachment attachment) {

        Attachment existingAttachment = attachmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Attachment not found"));

        existingAttachment.setFileName(attachment.getFileName());
        existingAttachment.setFileType(attachment.getFileType());
        existingAttachment.setFilePath(attachment.getFilePath());
        existingAttachment.setTask(attachment.getTask());

        Attachment updatedAttachment = attachmentRepository.save(existingAttachment);

        return convertToDTO(updatedAttachment);
    }

    @Override
    public void deleteAttachment(Long id) {

        Attachment attachment = attachmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Attachment not found"));

        attachmentRepository.delete(attachment);
    }

    private AttachmentDTO convertToDTO(Attachment attachment) {

        AttachmentDTO dto = new AttachmentDTO();

        dto.setId(attachment.getId());
        dto.setFileName(attachment.getFileName());
        dto.setFileType(attachment.getFileType());
        dto.setFilePath(attachment.getFilePath());

        if (attachment.getTask() != null) {
            dto.setTaskId(attachment.getTask().getId());
        }

        return dto;
    }
}