package com.company.whatsappbantracker.controller;

import java.io.ByteArrayOutputStream;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ExcelTemplateController {

    @GetMapping("/api/download/sample-excel")
    public ResponseEntity<byte[]> downloadSampleExcel() {

        try {

            XSSFWorkbook workbook = new XSSFWorkbook();

            XSSFSheet sheet =
                    workbook.createSheet("WhatsApp Ban Tracker");

            // Header Row
            Row header = sheet.createRow(0);

            header.createCell(0)
                    .setCellValue("phoneNumber");

            header.createCell(1)
                    .setCellValue("orgName");

            header.createCell(2)
                    .setCellValue("remarks");


            // Sample Row 1
            Row row1 = sheet.createRow(1);

            row1.createCell(0)
                    .setCellValue("917669607791");

            row1.createCell(1)
                    .setCellValue("AW Haridwar TP SN");

            row1.createCell(2)
                    .setCellValue("Testing");


            // Sample Row 2
            Row row2 = sheet.createRow(2);

            row2.createCell(0)
                    .setCellValue("918888888888");

            row2.createCell(1)
                    .setCellValue("Delhi Support Team");

            row2.createCell(2)
                    .setCellValue("Risky Number");


            // Auto size columns
            sheet.autoSizeColumn(0);
            sheet.autoSizeColumn(1);
            sheet.autoSizeColumn(2);

            ByteArrayOutputStream outputStream =
                    new ByteArrayOutputStream();

            workbook.write(outputStream);

            workbook.close();

            return ResponseEntity.ok()
                    .header(HttpHeaders.CONTENT_DISPOSITION,
                            "attachment; filename=sample_whatsapp_numbers.xlsx")
                    .contentType(
                            MediaType.APPLICATION_OCTET_STREAM)
                    .body(outputStream.toByteArray());

        } catch (Exception e) {

            return ResponseEntity.internalServerError().build();
        }
    }
}
