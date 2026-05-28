package com.WS101.etsek_system.controller;

import com.WS101.etsek_system.model.DocumentRequest;
import com.WS101.etsek_system.service.RequestService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/requests")
@CrossOrigin("*")

public class RequestController {

    private final RequestService requestService;

    public RequestController(RequestService requestService) {
        this.requestService = requestService;
    }

    @PostMapping
    public DocumentRequest createRequest(
            @RequestBody DocumentRequest request) {

        return requestService.createRequest(request);
    }

    @GetMapping
    public List<DocumentRequest> getAllRequests() {
        return requestService.getAllRequests();
    }

    @GetMapping("/{studentId}")
    public List<DocumentRequest> getStudentRequests(
            @PathVariable String studentId) {

        return requestService.getStudentRequests(studentId);
    }

    @PutMapping("/{id}")
    public DocumentRequest updateStatus(
            @PathVariable Long id,
            @RequestParam String status) {

        return requestService.updateStatus(id, status);
    }
}