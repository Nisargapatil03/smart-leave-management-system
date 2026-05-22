package com.project.leave_project.service;

import com.project.leave_project.entity.LeaveRequest;
import com.project.leave_project.repository.LeaveRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
public class LeaveService {

    @Autowired
    private LeaveRepository repository;

    public LeaveRequest applyLeave(LeaveRequest request) {

        request.setStatus("PENDING");

        return repository.save(request);
    }
    public LeaveRequest approveLeave(Long id) {

        LeaveRequest leaveRequest = repository.findById(id).orElse(null);

        if (leaveRequest != null) {

            leaveRequest.setStatus("APPROVED");

            return repository.save(leaveRequest);
        }

        return null;
    }
    public LeaveRequest rejectLeave(Long id) {

        LeaveRequest leaveRequest = repository.findById(id).orElse(null);

        if (leaveRequest != null) {

            leaveRequest.setStatus("REJECTED");

            return repository.save(leaveRequest);
        }

        return null;
    }
    public List<LeaveRequest> getAllLeaves() {

        return repository.findAll();
    }

}