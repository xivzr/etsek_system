package com.WS101.etsek_system.repository;

import com.WS101.etsek_system.model.DocumentRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface DocumentRequestRepository extends JpaRepository<DocumentRequest, Long> {
    // For student: view own requests
    List<DocumentRequest> findBySubmittedBy(String studentId);

}