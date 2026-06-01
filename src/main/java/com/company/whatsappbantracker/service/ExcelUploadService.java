package com.company.whatsappbantracker.service;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;

import java.io.InputStream;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDateTime;

import com.company.whatsappbantracker.entity.UploadActivity;

import com.company.whatsappbantracker.repository.UploadActivityRepository;

import com.company.whatsappbantracker.entity.WhatsappNumber;

import com.company.whatsappbantracker.enums.Status;

@Service
public class ExcelUploadService {

    @Autowired
    private WhatsappNumberService whatsappNumberService;
    @Autowired
    private UploadActivityRepository uploadActivityRepository;

    public void processExcel(MultipartFile file) {

        try {

            InputStream inputStream =
                    file.getInputStream();

            Workbook workbook =
                    new XSSFWorkbook(inputStream);
            int totalRows = 0;

            int newNumbers = 0;

            int duplicateNumbers = 0;

            Sheet sheet =
                    workbook.getSheetAt(0);

            // Skip header row
            for (int i = 1; i <= sheet.getLastRowNum(); i++) {

                Row row = sheet.getRow(i);

                if (row == null) {
                    continue;   
                }
                totalRows++;

                // PHONE NUMBER

                Cell phoneCell =
                        row.getCell(0);

                String phoneNumber = "";

                if (phoneCell != null) {

                    if (phoneCell.getCellType()
                            == CellType.NUMERIC) {

                        phoneNumber =
                                String.valueOf(
                                        (long) phoneCell
                                                .getNumericCellValue());

                    } else {

                        phoneNumber =
                                phoneCell
                                        .getStringCellValue();
                    }
                }

                // ORG NAME

                String orgName = "";

                Cell orgCell =
                        row.getCell(1);

                if (orgCell != null) {

                    orgName =
                            orgCell.getStringCellValue();
                }

                // REMARKS

                String remarks = "";

                Cell remarksCell =
                        row.getCell(2);

                if (remarksCell != null) {

                    remarks =
                            remarksCell.getStringCellValue();
                }

                WhatsappNumber number =
                        new WhatsappNumber();

                number.setPhoneNumber(phoneNumber);

                number.setOrgName(orgName);

                number.setRemarks(remarks);

                String cleanRemarks =
                        remarks == null
                        ? ""
                        : remarks.trim();

                if ("BAN".equalsIgnoreCase(cleanRemarks)) {

                    number.setFinalStatus(Status.BAN);

                } else if ("UNBAN".equalsIgnoreCase(cleanRemarks)) {

                    number.setFinalStatus(Status.UNBAN);

                }

                System.out.println("Remarks = " + cleanRemarks);
                System.out.println("Final Status = " + number.getFinalStatus());

                // Existing business logic
                boolean isNew =
                        whatsappNumberService
                                .addNumber(number);

                if (isNew) {

                    newNumbers++;

                } else {

                    duplicateNumbers++;
                }
            }
            
            UploadActivity activity =
                    new UploadActivity();

            activity.setFileName(
                    file.getOriginalFilename());

            activity.setTotalRows(totalRows);

            activity.setNewNumbers(newNumbers);

            activity.setDuplicateNumbers(
                    duplicateNumbers);

            activity.setUploadedAt(
                    LocalDateTime.now());

            uploadActivityRepository.save(activity);

            workbook.close();

        } catch (Exception e) {

            e.printStackTrace();

            throw new RuntimeException(
                    "Failed to process Excel file");
        }
    }
}