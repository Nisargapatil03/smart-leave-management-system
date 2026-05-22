package com.project.leave_project.service;

import com.project.leave_project.entity.LeaveRequest;
import com.project.leave_project.repository.LeaveRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class LeaveService {

    @Autowired
    private LeaveRepository repository;

    public LeaveRequest applyLeave(@org.jetbrains.annotations.NotNull LeaveRequest request) {

        request.setStatus("PENDING");

        return repository.save(request);
    }
}