package com.WS101.etsek_system.service;

import com.WS101.etsek_system.model.DocumentRequest;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RequestService {

    private final RequestRepository requestRepository;

    public RequestService(RequestRepository requestRepository) {
        this.requestRepository = requestRepository;
    }

    public DocumentRequest createRequest(DocumentRequest request) {

        request.setStatus("Pending");

        return requestRepository.save(request);
    }

    public List<DocumentRequest> getAllRequests() {
        return requestRepository.findAll();
    }

    public List<DocumentRequest> getStudentRequests(String studentId) {
        return requestRepository.findByStudentId(studentId);
    }

    public DocumentRequest updateStatus(Long id, String status) {

        DocumentRequest request =
                requestRepository.findById(id).orElse(null);

        if(request != null) {
            request.setStatus(status);
            return requestRepository.save(request);
        }

        return null;
    }
}