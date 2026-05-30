package com.company.whatsappbantracker.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.company.whatsappbantracker.entity.WhatsappNumber;
import com.company.whatsappbantracker.enums.Status;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface WhatsappNumberRepository
        extends JpaRepository<WhatsappNumber, Long> {

    Optional<WhatsappNumber> findByPhoneNumber(String phoneNumber);

    
    // Search using final status
    List<WhatsappNumber> findByFinalStatus(Status finalStatus);

    
    // Search using suggested status
    List<WhatsappNumber> findBySuggestedStatus(Status suggestedStatus);
    
    Long countByFinalStatus(Status finalStatus);
    
    List<WhatsappNumber> findByDeletedFalse();

    Long countByDeletedFalse();

    Long countByFinalStatusAndDeletedFalse(Status finalStatus);
    
    List<WhatsappNumber>
    findAllByDeletedFalseOrderByLastBannedDateDesc();
    Page<WhatsappNumber>
    findBySuggestedStatusAndDeletedFalse(
            Status status,
            Pageable pageable);
    
   
    
         Page<WhatsappNumber>
         findByDeletedFalse(Pageable pageable);
         
         Page<WhatsappNumber>
         findByFinalStatusAndDeletedFalse(
                 Status status,
                 Pageable pageable);
         
         @Query("""
        	       SELECT w FROM WhatsappNumber w
        	       WHERE w.deleted = false
        	       AND w.suggestedStatus = :status
        	       AND (
        	            LOWER(w.phoneNumber) LIKE LOWER(CONCAT('%', :keyword, '%'))
        	            OR
        	            LOWER(w.orgName) LIKE LOWER(CONCAT('%', :keyword, '%'))
        	       )
        	       """)
        	Page<WhatsappNumber> findRiskNumbers(
        	        @Param("status") Status status,
        	        @Param("keyword") String keyword,
        	        Pageable pageable);
         
         @Query("""
        	       SELECT w FROM WhatsappNumber w
        	       WHERE w.deleted = false
        	       AND (
        	            LOWER(w.phoneNumber) LIKE LOWER(CONCAT('%', :keyword, '%'))
        	            OR
        	            LOWER(w.orgName) LIKE LOWER(CONCAT('%', :keyword, '%'))
        	       )
        	       """)
        	Page<WhatsappNumber> searchNumbers(
        	        @Param("keyword") String keyword,
        	        Pageable pageable);
        
         
        
         
}