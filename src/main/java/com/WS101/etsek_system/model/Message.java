package com.WS101.etsek_system.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "messages")

@Data
@NoArgsConstructor
@AllArgsConstructor

public class Message {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String sender;

    private String receiver;

    private String content;

    private String timestamp;
}