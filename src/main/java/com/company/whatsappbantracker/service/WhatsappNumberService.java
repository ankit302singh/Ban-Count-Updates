package com.company.whatsappbantracker.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.company.whatsappbantracker.entity.WhatsappNumber;
import com.company.whatsappbantracker.enums.Status;
import com.company.whatsappbantracker.repository.WhatsappNumberRepository;

import java.time.LocalDateTime;

import com.company.whatsappbantracker.entity.WhatsappBanHistory;
import com.company.whatsappbantracker.repository.WhatsappBanHistoryRepository;

import com.company.whatsappbantracker.dto.DashboardSummaryResponse;

import com.company.whatsappbantracker.entity.UploadActivity;

import com.company.whatsappbantracker.repository.UploadActivityRepository;


import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
@Service
public class WhatsappNumberService {

    @Autowired
    private WhatsappNumberRepository repository;
    
    @Autowired
    private WhatsappBanHistoryRepository historyRepository;
    
    @Autowired
    private UploadActivityRepository
            uploadActivityRepository;
    
    
    private void saveHistory(WhatsappNumber number) {

        WhatsappBanHistory history = new WhatsappBanHistory();

        history.setPhoneNumber(number.getPhoneNumber());

        history.setBanCount(number.getBanCount());

        history.setSuggestedStatus(number.getSuggestedStatus());

        history.setFinalStatus(number.getFinalStatus());

        history.setUpdatedAt(LocalDateTime.now());

        historyRepository.save(history);
    }
    
    public List<UploadActivity>
    getUploadActivities() {

        return uploadActivityRepository
                .findAllByOrderByUploadedAtDesc();
    }


    // Add new number
    public boolean addNumber(
            WhatsappNumber number) {

        WhatsappNumber existingNumber =
                repository.findByPhoneNumber(
                        number.getPhoneNumber())
                .orElse(null);

        // Existing number found
        if (existingNumber != null) {

            // UNBAN upload
            if (number.getFinalStatus() == Status.UNBAN) {

                existingNumber.setFinalStatus(
                        Status.UNBAN);

                WhatsappNumber updatedNumber =
                        repository.save(existingNumber);

                saveHistory(updatedNumber);

                return false;
            }

            // BAN upload
            existingNumber.setBanCount(
                    existingNumber.getBanCount() + 1);

            updateSuggestedStatus(
                    existingNumber);

            existingNumber.setLastBannedDate(
                    LocalDate.now());

            existingNumber.setFinalStatus(
                    Status.BAN);

            WhatsappNumber updatedNumber =
                    repository.save(existingNumber);

            saveHistory(updatedNumber);

            return false;
        }

     // New UNBAN number not allowed
 
        if (number.getFinalStatus() == Status.UNBAN) {

            System.out.println(
                    "Skipped UNBAN number: "
                    + number.getPhoneNumber());

            return false;
        }

        // New number
        number.setBanCount(1);

        number.setSuggestedStatus(Status.ACTIVE);

        if (number.getFinalStatus() == null) {
            number.setFinalStatus(Status.ACTIVE);
        }

        number.setLastBannedDate(
                LocalDate.now());

        WhatsappNumber savedNumber =
                repository.save(number);

        saveHistory(savedNumber);

        return true;
    }

    // Increase ban count
    public WhatsappNumber increaseBanCount(Long id) {

        WhatsappNumber number = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Number not found"));

        // Increase count
        number.setBanCount(number.getBanCount() + 1);

        // Update last banned date
        number.setLastBannedDate(LocalDate.now());

        // Update suggested status only
        updateSuggestedStatus(number);

        // Save updated number
        WhatsappNumber updatedNumber = repository.save(number);

        // Save history
        saveHistory(updatedNumber);

        return updatedNumber;
    }


    // System suggested status logic
    private void updateSuggestedStatus(WhatsappNumber number) {

        int count = number.getBanCount();

        if (count >= 4) {
            number.setSuggestedStatus(Status.PERMANENT_BANNED);
        }
        else if (count == 3) {
            number.setSuggestedStatus(Status.RISK);
        }
        else {
            number.setSuggestedStatus(Status.ACTIVE);
        }
    }


    // Manual final status update
    public WhatsappNumber updateFinalStatus(Long id, Status finalStatus) {

        WhatsappNumber number = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Number not found"));

        number.setFinalStatus(finalStatus);

        WhatsappNumber updatedNumber = repository.save(number);

        saveHistory(updatedNumber);

        return updatedNumber;
    }


    // Get all numbers
    public List<WhatsappNumber> getAllNumbers() {

        return repository
                .findAllByDeletedFalseOrderByLastBannedDateDesc();
    }

    // Get risk numbers based on final status
    public Page<WhatsappNumber>
    getRiskNumbers(
            int page,
            int size) {

        Pageable pageable =
                PageRequest.of(
                        page,
                        size,
                        Sort.by("lastBannedDate")
                                .descending());

        return repository
                .findBySuggestedStatusAndDeletedFalse(
                        Status.RISK,
                        pageable);
    }


    // Get permanently banned numbers based on final status
    public List<WhatsappNumber>
    getPermanentBannedNumbers() {

        return repository.findAll()
                .stream()
                .filter(number ->

                    number.getFinalStatus() == Status.BAN ||

                    number.getFinalStatus() ==
                            Status.PERMANENT_BANNED
                )
                .toList();
    }
    
    public List<WhatsappBanHistory> getHistoryByPhoneNumber(
            String phoneNumber) {

        return historyRepository
                .findByPhoneNumberOrderByUpdatedAtDesc(
                        phoneNumber);
    }
    
    public DashboardSummaryResponse getDashboardSummary() {

        DashboardSummaryResponse response =
                new DashboardSummaryResponse();

        response.setTotalNumbers(
                repository.countByDeletedFalse());

        response.setRiskNumbers(

                (long) repository
                        .findBySuggestedStatus(Status.RISK)
                        .size());

        response.setPermanentBannedNumbers(
                repository.countByFinalStatusAndDeletedFalse(
                        Status.PERMANENT_BANNED));

        response.setTotalHistoryRecords(
                historyRepository.count());

        response.setActiveCount(

                repository.countByFinalStatusAndDeletedFalse(
                        Status.ACTIVE)
        );

        response.setRiskCount(

                repository.countByFinalStatusAndDeletedFalse(
                        Status.RISK)
        );

        response.setBanCount(

                repository.countByFinalStatusAndDeletedFalse(
                        Status.BAN)
        );

        response.setUnbanCount(

                repository.countByFinalStatusAndDeletedFalse(
                        Status.UNBAN)
        );

        response.setPermanentBannedCount(

                repository.countByFinalStatusAndDeletedFalse(
                        Status.PERMANENT_BANNED)
        );

        return response;
    }
    
    public void softDeleteNumber(Long id) {

        WhatsappNumber number = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Number not found"));

        number.setDeleted(true);

        repository.save(number);
    }
    
    public WhatsappNumber updateNumber(
            Long id,
            WhatsappNumber updatedNumber) {

        WhatsappNumber existingNumber =
                repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Number not found"));

        existingNumber.setOrgName(
                updatedNumber.getOrgName());

        existingNumber.setRemarks(
                updatedNumber.getRemarks());

        existingNumber.setFinalStatus(
                updatedNumber.getFinalStatus());

        WhatsappNumber savedNumber =
                repository.save(existingNumber);

        saveHistory(savedNumber);

        return savedNumber;
    }
    
    public Page<WhatsappNumber>
    searchNumbers(
            String keyword,
            int page,
            int size) {

        Pageable pageable =
                PageRequest.of(
                        page,
                        size,
                        Sort.by("lastBannedDate")
                                .descending());

        return repository.searchNumbers(
                keyword,
                pageable);
    }
    
    public Page<WhatsappNumber>
    getPaginatedNumbers(
            int page,
            int size) {

        Pageable pageable =
                PageRequest.of(
                        page,
                        size,
                        Sort.by("lastBannedDate")
                                .descending());

        return repository
                .findByDeletedFalse(pageable);
    }
    
    public Page<WhatsappNumber>
    getPaginatedRiskNumbers(
            int page,
            int size) {

        Pageable pageable =
                PageRequest.of(
                        page,
                        size,
                        Sort.by("lastBannedDate")
                                .descending());

        return repository
                .findBySuggestedStatusAndDeletedFalse(
                        Status.RISK,
                        pageable);
    }
    
    public Page<WhatsappNumber>
    searchRiskNumbers(
            String keyword,
            int page,
            int size) {

        Pageable pageable =
                PageRequest.of(
                        page,
                        size,
                        Sort.by("lastBannedDate")
                                .descending());

        return repository.findRiskNumbers(
                Status.RISK,
                keyword,
                pageable);
    }
    
    public void deleteNumber(Long id) {

        WhatsappNumber number =
                repository.findById(id)
                        .orElseThrow();

        number.setDeleted(true);

        repository.save(number);
    }
    
    public WhatsappNumber
    getNumberById(Long id) {

        return repository
                .findById(id)
                .orElseThrow();
    }
    
    public void updateNumber(

            Long id,

            String orgName,

            String remarks,

            Status finalStatus) {

        WhatsappNumber number =
                repository.findById(id)
                        .orElseThrow();

        number.setOrgName(orgName);

        number.setRemarks(remarks);

        number.setFinalStatus(finalStatus);

        WhatsappNumber updatedNumber =
                repository.save(number);

        saveHistory(updatedNumber);
    }
    
    public Page<WhatsappNumber>
    getPaginatedBannedNumbers(
            int page,
            int size) {

        Pageable pageable =
                PageRequest.of(
                        page,
                        size,
                        Sort.by("lastBannedDate")
                                .descending());

        return repository
                .findByFinalStatusAndDeletedFalse(
                        Status.PERMANENT_BANNED,
                        pageable);
    }
    
    public Page<WhatsappNumber>
    searchPermanentBannedNumbers(
            String keyword,
            int page,
            int size) {

        Pageable pageable =
                PageRequest.of(
                        page,
                        size,
                        Sort.by("lastBannedDate")
                                .descending());

        return repository.findRiskNumbers(
                Status.PERMANENT_BANNED,
                keyword,
                pageable);
    }
    
    public List<WhatsappNumber>
    getRecentActivities() {

        return repository
                .findAllByDeletedFalseOrderByLastBannedDateDesc();
    }
    
    public List<WhatsappBanHistory>
    getRecentHistory() {

        return historyRepository
                .findAllByOrderByUpdatedAtDesc();
    }
    
    public void addManualNumber(
            WhatsappNumber number) {

        WhatsappNumber existingNumber =
                repository.findByPhoneNumber(
                        number.getPhoneNumber())
                .orElse(null);

        // Number already exists
        if (existingNumber != null) {

            // BAN
            if (number.getFinalStatus() == Status.BAN) {

                existingNumber.setBanCount(
                        existingNumber.getBanCount() + 1);

                updateSuggestedStatus(
                        existingNumber);

                existingNumber.setLastBannedDate(
                        LocalDate.now());

                existingNumber.setFinalStatus(
                        Status.BAN);
            }

            // UNBAN
            else if (number.getFinalStatus() == Status.UNBAN) {

                existingNumber.setFinalStatus(
                        Status.UNBAN);
            }

            // ACTIVE / RISK / PERMANENT_BANNED
            else {

                existingNumber.setFinalStatus(
                        number.getFinalStatus());
            }

            WhatsappNumber updatedNumber =
                    repository.save(existingNumber);

            saveHistory(updatedNumber);

            return;
        }

        // New Number

        if (number.getFinalStatus() == Status.UNBAN) {

            throw new RuntimeException(
                    "Cannot create a new number as UNBAN");
        }

        number.setBanCount(1);

        number.setSuggestedStatus(
                Status.ACTIVE);

        number.setLastBannedDate(
                LocalDate.now());

        WhatsappNumber savedNumber =
                repository.save(number);

        saveHistory(savedNumber);
    }
    
    
}