package com.company.whatsappbantracker.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.ui.Model;
import org.springframework.data.domain.Page;

import com.company.whatsappbantracker.entity.WhatsappNumber;
import com.company.whatsappbantracker.service.WhatsappNumberService;

import com.company.whatsappbantracker.dto.FinalStatusUpdateRequest;
import com.company.whatsappbantracker.enums.Status;

import com.company.whatsappbantracker.entity.WhatsappBanHistory;
import com.company.whatsappbantracker.dto.DashboardSummaryResponse;

@RestController
@RequestMapping("/api/numbers")
public class WhatsappNumberController {

    @Autowired
    private WhatsappNumberService service;


    // Add new number
    @PostMapping
    public String addNumber(
            @RequestBody WhatsappNumber number) {

        boolean isNew =
                service.addNumber(number);

        if (isNew) {

            return "New number added";

        } else {

            return "Duplicate number updated";
        }
    }

    // Increase ban count
    @PutMapping("/{id}/ban")
    public WhatsappNumber increaseBan(@PathVariable Long id) {

        return service.increaseBanCount(id);
    }
    
    @PutMapping("/{id}/final-status")
    public WhatsappNumber updateFinalStatus(
            @PathVariable Long id,
            @RequestBody FinalStatusUpdateRequest request) {

        return service.updateFinalStatus(id, request.getFinalStatus());
    }
    
    @PutMapping("/{id}/edit")
    public WhatsappNumber updateNumber(
            @PathVariable Long id,
            @RequestBody WhatsappNumber updatedNumber) {

        return service.updateNumber(id, updatedNumber);
    }


    // Get all numbers
    @GetMapping
    public List<WhatsappNumber> getAllNumbers() {

        return service.getAllNumbers();
    }


    // Get risk numbers
    
    
    // Get permanently banned numbers
    @GetMapping("/permanent")
    public List<WhatsappNumber> getPermanentNumbers() {

        return service.getPermanentBannedNumbers();
    }
    @GetMapping("/history/{phoneNumber}")
    public List<WhatsappBanHistory> getHistory(
            @PathVariable String phoneNumber) {

        return service.getHistoryByPhoneNumber(phoneNumber);
    }
    @GetMapping("/dashboard/summary")
    public DashboardSummaryResponse getDashboardSummary() {

        return service.getDashboardSummary();
    }
    
    @DeleteMapping("/{id}")
    public String deleteNumber(@PathVariable Long id) {

        service.softDeleteNumber(id);

        return "Number deleted successfully";
    }
}
