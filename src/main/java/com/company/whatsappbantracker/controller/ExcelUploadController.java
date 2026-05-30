package com.company.whatsappbantracker.controller;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import com.company.whatsappbantracker.service.ExcelExportService;
import com.company.whatsappbantracker.service.ExcelUploadService;
import java.io.InputStream;

import org.springframework.core.io.InputStreamResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

@Controller
@RequestMapping("/api/upload")
public class ExcelUploadController {

    @Autowired
    private ExcelUploadService excelUploadService;
    
    @Autowired
    private ExcelExportService excelExportService;
    
    @PostMapping("/excel")
    public String uploadExcel(
            @RequestParam("file") MultipartFile file) {

        try {

            excelUploadService.processExcel(file);

        } catch (Exception e) {

            e.printStackTrace();
        }

        // Redirect back to dashboard
        return "redirect:/numbers/all";
    }
    
    @GetMapping("/export/excel")
    public ResponseEntity<InputStreamResource>
    exportExcel() {

        InputStream inputStream =
                excelExportService.exportExcel();

        HttpHeaders headers =
                new HttpHeaders();

        headers.add(
                "Content-Disposition",
                "attachment; filename=whatsapp_numbers.xlsx");

        return ResponseEntity.ok()
                .headers(headers)
                .contentType(
                        MediaType.parseMediaType(
                                "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"))
                .body(
                        new InputStreamResource(inputStream));
    }
    
    @GetMapping("/sample")
    public ResponseEntity<InputStreamResource>
    downloadSampleExcel() {

        try {

            XSSFWorkbook workbook =
                    new XSSFWorkbook();

            XSSFSheet sheet =
                    workbook.createSheet("Sample");

            // Header

            Row header =
                    sheet.createRow(0);

            header.createCell(0)
                    .setCellValue("phoneNumber");

            header.createCell(1)
                    .setCellValue("orgName");

            header.createCell(2)
                    .setCellValue("remarks");

            // Sample Row

            Row sample =
                    sheet.createRow(1);

            sample.createCell(0)
                    .setCellValue("919355833049");

            sample.createCell(1)
                    .setCellValue("Sample Organization");

            sample.createCell(2)
                    .setCellValue("Ban");

            ByteArrayOutputStream out =
                    new ByteArrayOutputStream();

            workbook.write(out);

            workbook.close();

            InputStream inputStream =
                    new ByteArrayInputStream(
                            out.toByteArray());

            HttpHeaders headers =
                    new HttpHeaders();

            headers.add(
                    "Content-Disposition",
                    "attachment; filename=sample_excel.xlsx");

            return ResponseEntity.ok()
                    .headers(headers)
                    .contentType(
                            MediaType.parseMediaType(
                                    "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"))
                    .body(
                            new InputStreamResource(inputStream));

        } catch (Exception e) {

            throw new RuntimeException(
                    "Failed to download sample");
        }
    }
}