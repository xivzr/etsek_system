
package com.WS101.etsek_system.controller;

import com.WS101.etsek_system.model.DocumentRequest;
import com.WS101.etsek_system.service.DocumentRequestService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/requests")
@CrossOrigin(origins = "*") // allow your frontend
public class DocumentRequestController {

    @Autowired
    private DocumentRequestService service;

    // ✅ new-request.html → submit form
    @PostMapping
    public DocumentRequest submit(@RequestBody DocumentRequest req) {
        return service.create(req);
    }

    // ✅ dashboard.html / tracking.html → student view
    @GetMapping("/student/{studentId}")
    public List<DocumentRequest> getMy(@PathVariable String studentId) {
        return service.getMyRequests(studentId);
    }

    // ✅ staff-dashboard.html → staff view all
    @GetMapping("/all")
    public List<DocumentRequest> getAll() {
        return service.getAllRequests();
    }

    // ✅ staff-dashboard.html → update status
    @PutMapping("/{id}/status")
    public DocumentRequest update(@PathVariable Long id,
                                  @RequestParam String status,
                                  @RequestParam(required = false) String estimatedTime) {
        return service.updateStatus(id, status, estimatedTime);
    }
}