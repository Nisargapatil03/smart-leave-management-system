package com.project.leave_project.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class LeaveRequest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String reason;

    private int days;

    private String status;

    private Long employeeId;

    public void setStatus(String pending) {
    }
}