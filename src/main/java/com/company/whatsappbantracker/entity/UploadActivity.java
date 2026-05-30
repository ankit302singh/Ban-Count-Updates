package com.company.whatsappbantracker.entity;

import java.time.LocalDateTime;

import jakarta.persistence.*;

@Entity
@Table(name = "upload_activity")
public class UploadActivity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String fileName;

    private Integer totalRows;

    private Integer newNumbers;

    private Integer duplicateNumbers;

    private LocalDateTime uploadedAt;

    public Long getId() {
        return id;
    }

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public Integer getTotalRows() {
        return totalRows;
    }

    public void setTotalRows(Integer totalRows) {
        this.totalRows = totalRows;
    }

    public Integer getNewNumbers() {
        return newNumbers;
    }

    public void setNewNumbers(Integer newNumbers) {
        this.newNumbers = newNumbers;
    }

    public Integer getDuplicateNumbers() {
        return duplicateNumbers;
    }

    public void setDuplicateNumbers(Integer duplicateNumbers) {
        this.duplicateNumbers = duplicateNumbers;
    }

    public LocalDateTime getUploadedAt() {
        return uploadedAt;
    }

    public void setUploadedAt(LocalDateTime uploadedAt) {
        this.uploadedAt = uploadedAt;
    }
}