package com.example.n8n.dto;

import lombok.*;

@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ComplaintRequest {
    private String description;
    private String category;
    private String priority;
    private String status;
    private String department;
}
