package com.example.n8n.controller;

import com.example.n8n.dto.ComplaintRequest;
import com.example.n8n.model.Complaint;
import com.example.n8n.repository.ComplaintRepository;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
@CrossOrigin
public class UserController {
    final private ComplaintRepository complaintRepository;

    public UserController(ComplaintRepository complaintRepository) {
        this.complaintRepository = complaintRepository;
    }

    @PostMapping("/new-complaint")
    public Complaint createComplaintRequest(@RequestBody ComplaintRequest complaintRequest) {
        // In a real application, you would save the complaint to the database here.
        Complaint complaint = new Complaint();
        complaint.setDescription(complaintRequest.getDescription());
        complaint.setCategory(complaintRequest.getCategory());
        complaint.setPriority(complaintRequest.getPriority());
        complaint.setStatus(complaintRequest.getStatus());
        complaint.setDepartment(complaintRequest.getDepartment());
        return complaintRepository.save(complaint);
    }
}
