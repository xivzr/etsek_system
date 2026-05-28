package com.WS101.etsek_system.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "feedbacks")

@Data
@NoArgsConstructor
@AllArgsConstructor

public class Feedback {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String studentName;

    private String message;

    private int rating;
}