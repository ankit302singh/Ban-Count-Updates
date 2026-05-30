package com.company.whatsappbantracker.entity;

import java.time.LocalDateTime;

import com.company.whatsappbantracker.enums.Status;

import jakarta.persistence.*;

@Entity
@Table(name = "whatsapp_ban_history")
public class WhatsappBanHistory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String phoneNumber;

    private Integer banCount;

    @Enumerated(EnumType.STRING)
    private Status suggestedStatus;

    @Enumerated(EnumType.STRING)
    private Status finalStatus;

    private LocalDateTime updatedAt;


    // Getters and Setters

    public Long getId() {
        return id;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public Integer getBanCount() {
        return banCount;
    }

    public void setBanCount(Integer banCount) {
        this.banCount = banCount;
    }

    public Status getSuggestedStatus() {
        return suggestedStatus;
    }

    public void setSuggestedStatus(Status suggestedStatus) {
        this.suggestedStatus = suggestedStatus;
    }

    public Status getFinalStatus() {
        return finalStatus;
    }

    public void setFinalStatus(Status finalStatus) {
        this.finalStatus = finalStatus;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
}
