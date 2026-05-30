package com.company.whatsappbantracker.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;

import com.company.whatsappbantracker.enums.Status;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "whatsapp_numbers")
public class WhatsappNumber {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private String phoneNumber;

    private String orgName;

    private Integer banCount = 0;

    @Enumerated(EnumType.STRING)
    private Status suggestedStatus = Status.ACTIVE;

    @Enumerated(EnumType.STRING)
    private Status finalStatus = Status.ACTIVE;

    private String remarks;

    private LocalDate lastBannedDate;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    
    // Getters and Setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getOrgName() {
        return orgName;
    }

    public void setOrgName(String orgName) {
        this.orgName = orgName;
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

    public String getRemarks() {
        return remarks;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }

    public LocalDate getLastBannedDate() {
        return lastBannedDate;
    }

    public void setLastBannedDate(LocalDate lastBannedDate) {
        this.lastBannedDate = lastBannedDate;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
    
    private Boolean deleted = false;


	public Boolean getDeleted() {
		return deleted;
	}

	public void setDeleted(Boolean deleted) {
		this.deleted = deleted;
	}
}