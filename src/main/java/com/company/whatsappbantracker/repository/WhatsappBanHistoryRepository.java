package com.company.whatsappbantracker.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.company.whatsappbantracker.entity.WhatsappBanHistory;

public interface WhatsappBanHistoryRepository
        extends JpaRepository<WhatsappBanHistory, Long> {

    List<WhatsappBanHistory> findByPhoneNumber(String phoneNumber);
    
    List<WhatsappBanHistory>
    findAllByOrderByUpdatedAtDesc();
    
    List<WhatsappBanHistory>
    findByPhoneNumberOrderByUpdatedAtDesc(
            String phoneNumber);
    
}