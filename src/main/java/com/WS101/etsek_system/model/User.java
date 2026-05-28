package com.WS101.etsek_system.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;

@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // ✅ ADD THIS FIELD — this is what your system uses for login
    private String studentId;

    private String firstname;
    private String lastname;
    private String email;
    private String password;

    // ✅ ADD ROLE — student / staff / admin
    @Enumerated(EnumType.STRING)
    private Role role;

    public User() {
    }

    public User(Long id, String studentId, String firstname, String lastname, String email, String password, Role role) {
        this.id = id;
        this.studentId = studentId;
        this.firstname = firstname;
        this.lastname = lastname;
        this.email = email;
        this.password = password;
        this.role = role;
    }

    // ✅ ADD GETTER + SETTER for studentId
    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    // ✅ ADD GETTER + SETTER for role
    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }

    // YOUR ORIGINAL GETTERS & SETTERS (keep all of these)
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFirstname() {
        return firstname;
    }

    public void setFirstname(String firstname) {
        this.firstname = firstname;
    }

    public String getLastname() {
        return lastname;
    }

    public void setLastname(String lastname) {
        this.lastname = lastname;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}

// ✅ CREATE ROLE ENUM (same package)
enum Role {
    STUDENT, STAFF, ADMIN
}