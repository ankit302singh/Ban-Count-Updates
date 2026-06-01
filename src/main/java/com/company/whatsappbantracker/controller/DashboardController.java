package com.company.whatsappbantracker.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.data.domain.Page;

import com.company.whatsappbantracker.dto.DashboardSummaryResponse;
import com.company.whatsappbantracker.service.WhatsappNumberService;

import com.company.whatsappbantracker.entity.WhatsappNumber;
import org.springframework.web.bind.annotation.PathVariable;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.company.whatsappbantracker.enums.Status;
import com.company.whatsappbantracker.entity.UploadActivity;

import org.springframework.web.bind.annotation.ModelAttribute;


@Controller
public class DashboardController {

    @Autowired
    private WhatsappNumberService service;

    @GetMapping("/")
    public String dashboard(Model model) {

        DashboardSummaryResponse summary =
                service.getDashboardSummary();

        model.addAttribute(
                "summary",
                summary);

        model.addAttribute(
                "recentHistory",
                service.getRecentHistory());
        
        model.addAttribute(
                "uploadActivities",
                service.getUploadActivities());

        return "dashboard";
    }
   
    @GetMapping("/numbers/all")
    public String allNumbers(

            @RequestParam(defaultValue = "")
            String keyword,

            @RequestParam(defaultValue = "0")
            int page,

            Model model) {

    	DashboardSummaryResponse summary =
    	        service.getDashboardSummary();

    	model.addAttribute(
    	        "summary",
    	        summary);

    	Page<WhatsappNumber> numbersPage;

    	if (keyword != null &&
    	    !keyword.isBlank()) {

    	    numbersPage =
    	            service.searchNumbers(
    	                    keyword,
    	                    page,
    	                    50);

    	} else {

    	    numbersPage =
    	            service.getPaginatedNumbers(
    	                    page,
    	                    50);
    	}

    	model.addAttribute(
    	        "numbers",
    	        numbersPage.getContent());

    	model.addAttribute(
    	        "currentPage",
    	        page);

    	model.addAttribute(
    	        "totalPages",
    	        numbersPage.getTotalPages());

    	model.addAttribute(
    	        "keyword",
    	        keyword);

    	return "all-numbers";
    }
    
    @GetMapping("/numbers/risk")
    public String riskNumbers(

            @RequestParam(defaultValue = "")
            String keyword,

            @RequestParam(defaultValue = "0")
            int page,

            Model model) {

        DashboardSummaryResponse summary =
                service.getDashboardSummary();

        model.addAttribute(
                "summary",
                summary);

        Page<WhatsappNumber> numbersPage;

        if (keyword != null &&
                !keyword.isBlank()) {

            numbersPage =
                    service.searchRiskNumbers(
                            keyword,
                            page,
                            10);

        } else {

            numbersPage =
                    service.getPaginatedRiskNumbers(
                            page,
                            10);
        }

        model.addAttribute(
                "numbers",
                numbersPage.getContent());

        model.addAttribute(
                "currentPage",
                page);

        model.addAttribute(
                "totalPages",
                numbersPage.getTotalPages());

        model.addAttribute(
                "keyword",
                keyword);

        return "risk-numbers";
    }
    
    @GetMapping("/numbers/banned")
    public String bannedNumbers(

            @RequestParam(defaultValue = "")
            String keyword,

            @RequestParam(defaultValue = "0")
            int page,

            Model model) {

        DashboardSummaryResponse summary =
                service.getDashboardSummary();

        model.addAttribute(
                "summary",
                summary);

        Page<WhatsappNumber> numbersPage;

        if (keyword != null &&
                !keyword.isBlank()) {

            numbersPage =
                    service.searchPermanentBannedNumbers(
                            keyword,
                            page,
                            10);

        } else {

            numbersPage =
                    service.getPaginatedBannedNumbers(
                            page,
                            10);
        }

        model.addAttribute(
                "numbers",
                numbersPage.getContent());

        model.addAttribute(
                "currentPage",
                page);

        model.addAttribute(
                "totalPages",
                numbersPage.getTotalPages());

        model.addAttribute(
                "keyword",
                keyword);

        return "banned-numbers";
    }
    
    @GetMapping("/upload-center")
    public String uploadCenter() {

        return "upload-center";
    }
    
    @GetMapping("/numbers/delete/{id}")
    public String deleteNumber(
            @PathVariable Long id) {

        service.deleteNumber(id);

        return "redirect:/numbers/all";
    }
    
    @GetMapping("/numbers/edit/{id}")
    public String editNumber(
            @PathVariable Long id,
            Model model) {

        WhatsappNumber number =
                service.getNumberById(id);

        model.addAttribute(
                "number",
                number);

        return "edit-number";
    }
    
    @PostMapping("/numbers/update")
    public String updateNumber(

            @RequestParam Long id,

            @RequestParam String orgName,

            @RequestParam String remarks,

            @RequestParam Status finalStatus) {

        service.updateNumber(
                id,
                orgName,
                remarks,
                finalStatus);

        return "redirect:/numbers/all";
    }
    
    @GetMapping("/history/{phoneNumber}")
    public String numberHistory(
            @PathVariable String phoneNumber,
            Model model) {

        model.addAttribute(
                "phoneNumber",
                phoneNumber);

        model.addAttribute(
                "historyList",
                service.getHistoryByPhoneNumber(
                        phoneNumber));

        return "history";
    }
    
    @GetMapping("/add-number")
    public String addNumberPage(
            Model model) {

        model.addAttribute(
                "number",
                new WhatsappNumber());

        return "add-number";
    }
    
    @PostMapping("/add-number")
    public String saveNumber(
            @ModelAttribute WhatsappNumber number,
            Model model) {

        try {

        	service.addManualNumber(number);

        	return "redirect:/numbers/all";

        } catch (RuntimeException e) {

            model.addAttribute(
                    "number",
                    number);

            model.addAttribute(
                    "error",
                    e.getMessage());

            return "add-number";
        }
    }
}