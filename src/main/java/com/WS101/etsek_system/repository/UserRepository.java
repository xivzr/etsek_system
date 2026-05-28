package com.WS101.etsek_system.repository;

import com.WS101.etsek_system.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {

    User findByStudentId(String studentId);

    User findByEmail(String email);
}