package com.WS101.etsek_system.service;

import com.WS101.etsek_system.model.DocumentRequest;
import com.WS101.etsek_system.repository.DocumentRequestRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
// ✅ ADD THIS IMPORT
import java.time.LocalDate;
import java.util.List;

@Service
public class DocumentRequestService {

    @Autowired
    private DocumentRequestRepository repo;

    // ✅ FR-5, FR-6, FR-7: Submit new request
    public DocumentRequest create(DocumentRequest req) {
        req.setStatus("PENDING"); // default status
        // ✅ NOW setDateSubmitted EXISTS — NO ERROR
        req.setDateSubmitted(LocalDate.now().toString());
        return repo.save(req);
    }

    // ✅ FR-8, FR-15: Student view own requests
    public List<DocumentRequest> getMyRequests(String studentId) {
        return repo.findBySubmittedBy(studentId);
    }

    // ✅ Staff: view all
    public List<DocumentRequest> getAllRequests() {
        return repo.findAll();
    }

    // ✅ FR-9, FR-10: Staff update status
    public DocumentRequest updateStatus(Long id, String newStatus, String estimatedTime) {
        DocumentRequest r = repo.findById(id).orElseThrow(() -> new RuntimeException("Request not found"));
        r.setStatus(newStatus);
        r.setEstimatedTime(estimatedTime);
        return repo.save(r);
    }
}