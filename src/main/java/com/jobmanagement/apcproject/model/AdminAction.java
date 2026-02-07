package com.jobmanagement.apcproject.model;


import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "admin_actions")
public class AdminAction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long actionId;

    @ManyToOne
    @JoinColumn(name = "admin_id", nullable = false)  // FK to User with ADMIN role
    private User admin;

    @Column(nullable = false)
    private String actionType;  // BLOCK_USER, DELETE_JOB, etc.

    @Column(nullable = false, length = 1000)
    private String description;

    @Column(nullable = false)
    private LocalDateTime actionTime;

    // -------------------- Constructors --------------------
    public AdminAction() {
        this.actionTime = LocalDateTime.now();
    }

    public AdminAction(Long actionId, User admin, String actionType, String description, LocalDateTime actionTime) {
        this.actionId = actionId;
        this.admin = admin;
        this.actionType = actionType;
        this.description = description;
        this.actionTime = actionTime;
    }

    // -------------------- Getters & Setters --------------------
    public Long getActionId() {
        return actionId;
    }

    public void setActionId(Long actionId) {
        this.actionId = actionId;
    }

    public User getAdmin() {
        return admin;
    }

    public void setAdmin(User admin) {
        this.admin = admin;
    }

    public String getActionType() {
        return actionType;
    }

    public void setActionType(String actionType) {
        this.actionType = actionType;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalDateTime getActionTime() {
        return actionTime;
    }

    public void setActionTime(LocalDateTime actionTime) {
        this.actionTime = actionTime;
    }
}

