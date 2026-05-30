package com.company.whatsappbantracker.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.company.whatsappbantracker.entity.UploadActivity;

public interface UploadActivityRepository
        extends JpaRepository<UploadActivity, Long> {

    List<UploadActivity>
    findAllByOrderByUploadedAtDesc();
}