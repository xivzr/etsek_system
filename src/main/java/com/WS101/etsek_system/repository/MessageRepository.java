package com.WS101.etsek_system.repository;

import com.WS101.etsek_system.model.Message;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MessageRepository extends JpaRepository<Message, Long> {
}