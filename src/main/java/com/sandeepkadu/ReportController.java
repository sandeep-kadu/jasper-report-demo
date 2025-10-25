package com.sandeepkadu;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.core.io.Resource;
import org.springframework.http.ContentDisposition;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import net.sf.jasperreports.engine.JRException;
import java.io.FileNotFoundException;

@RestController
@RequestMapping("/api/reports")
public class ReportController {
    
    @Autowired
    private ReportService reportService;
    
    @GetMapping("/generate")
    public String generateReport() {
        try {
            return reportService.generateReport();
        } catch (FileNotFoundException | JRException e) {
            e.printStackTrace();
            return "Error generating report: " + e.getMessage();
        }
    }
    
    @GetMapping("/download")
    public ResponseEntity<Resource> downloadReport() {
        try {
            byte[] reportContent = reportService.generateReportAsBytes();
            
            ByteArrayResource resource = new ByteArrayResource(reportContent);
            
            return ResponseEntity.ok()
                    .contentType(MediaType.APPLICATION_PDF)
                    .header(HttpHeaders.CONTENT_DISPOSITION, 
                           "attachment; filename=EmployeeReport.pdf")
                    .body(resource);
                    
        } catch (FileNotFoundException | JRException e) {
            e.printStackTrace();
            return ResponseEntity.internalServerError().build();
        }
    }
}