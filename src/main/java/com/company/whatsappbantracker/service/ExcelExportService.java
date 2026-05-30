package com.company.whatsappbantracker.service;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.util.List;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.company.whatsappbantracker.entity.WhatsappNumber;
import com.company.whatsappbantracker.repository.WhatsappNumberRepository;

@Service
public class ExcelExportService {

    @Autowired
    private WhatsappNumberRepository repository;

    public ByteArrayInputStream exportExcel() {

        try {

            List<WhatsappNumber> numbers =
                    repository.findAll();

            XSSFWorkbook workbook =
                    new XSSFWorkbook();

            XSSFSheet sheet =
                    workbook.createSheet("WhatsApp Numbers");

            // Header Row

            Row header =
                    sheet.createRow(0);

            header.createCell(0)
                    .setCellValue("Phone Number");

            header.createCell(1)
                    .setCellValue("Organization Name");

            header.createCell(2)
                    .setCellValue("Ban Count");

            header.createCell(3)
                    .setCellValue("Suggested Status");

            header.createCell(4)
                    .setCellValue("Final Status");

            header.createCell(5)
                    .setCellValue("Remarks");

            // Data Rows

            int rowNum = 1;

            for (WhatsappNumber number : numbers) {

                Row row =
                        sheet.createRow(rowNum++);

                row.createCell(0)
                        .setCellValue(
                                number.getPhoneNumber());

                row.createCell(1)
                        .setCellValue(
                                number.getOrgName());

                row.createCell(2)
                        .setCellValue(
                                number.getBanCount());

                row.createCell(3)
                        .setCellValue(
                                String.valueOf(
                                        number.getSuggestedStatus()));

                row.createCell(4)
                        .setCellValue(
                                String.valueOf(
                                        number.getFinalStatus()));

                row.createCell(5)
                        .setCellValue(
                                number.getRemarks());
            }

            ByteArrayOutputStream out =
                    new ByteArrayOutputStream();

            workbook.write(out);

            workbook.close();

            return new ByteArrayInputStream(
                    out.toByteArray());

        } catch (Exception e) {

            throw new RuntimeException(
                    "Failed to export Excel");
        }
    }
}