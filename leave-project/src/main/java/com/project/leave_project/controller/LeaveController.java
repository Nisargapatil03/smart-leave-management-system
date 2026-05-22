package com.project.leave_project.controller;

import com.project.leave_project.entity.LeaveRequest;
import com.project.leave_project.service.LeaveService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/leave")
public class LeaveController {

    @Autowired
    private LeaveService service;

    @PostMapping("/apply")
    public LeaveRequest applyLeave(@RequestBody LeaveRequest request) {

        return service.applyLeave(request);
    }
    @PutMapping("/approve/{id}")
    public LeaveRequest approveLeave(@PathVariable Long id) {

        return service.approveLeave(id);
    }
    @PutMapping("/reject/{id}")
    public LeaveRequest rejectLeave(@PathVariable Long id) {

        return service.rejectLeave(id);
    }
    @GetMapping("/all")
    public List<LeaveRequest> getAllLeaves() {

        return service.getAllLeaves();
    }
}