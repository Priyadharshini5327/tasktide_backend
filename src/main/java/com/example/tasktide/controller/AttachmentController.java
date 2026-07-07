package com.example.tasktide.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.tasktide.dto.AttachmentDTO;
import com.example.tasktide.entity.Attachment;
import com.example.tasktide.service.AttachmentService;

@RestController
@RequestMapping("/attachments")
public class AttachmentController {

    @Autowired
    private AttachmentService attachmentService;

    @PostMapping
    public AttachmentDTO saveAttachment(@RequestBody Attachment attachment) {

        return attachmentService.saveAttachment(attachment);
    }

    @GetMapping
    public List<AttachmentDTO> getAllAttachments() {

        return attachmentService.getAllAttachments();
    }

    @GetMapping("/{id}")
    public AttachmentDTO getAttachmentById(@PathVariable Long id) {

        return attachmentService.getAttachmentById(id);
    }

    @PutMapping("/{id}")
    public AttachmentDTO updateAttachment(@PathVariable Long id,
                                          @RequestBody Attachment attachment) {

        return attachmentService.updateAttachment(id, attachment);
    }

    @DeleteMapping("/{id}")
    public String deleteAttachment(@PathVariable Long id) {

        attachmentService.deleteAttachment(id);

        return "Attachment Deleted Successfully";
    }
}