package com.example.tasktide.service;

import java.util.List;

import com.example.tasktide.dto.AttachmentDTO;
import com.example.tasktide.entity.Attachment;

public interface AttachmentService {

    AttachmentDTO saveAttachment(Attachment attachment);

    List<AttachmentDTO> getAllAttachments();

    AttachmentDTO getAttachmentById(Long id);

    AttachmentDTO updateAttachment(Long id, Attachment attachment);

    void deleteAttachment(Long id);
}