package com.sandeepkadu;

import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.ResourceUtils;

import java.io.File;
import java.io.FileNotFoundException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class ReportService {
    
    @Autowired
    private EmployeeService employeeService;
    
    public String generateReport() throws FileNotFoundException, JRException {
        // Get employee data
        List<Employee> employees = employeeService.getAllEmployees();
        
        // Load the JRXML file
        File file = ResourceUtils.getFile("classpath:reports/employee_report.jrxml");
        JasperReport jasperReport = JasperCompileManager.compileReport(file.getAbsolutePath());
        
        // Create data source
        JRBeanCollectionDataSource dataSource = new JRBeanCollectionDataSource(employees);
        
        // Add parameters
        Map<String, Object> parameters = new HashMap<>();
        parameters.put("createdBy", "Spring Boot Application");
        parameters.put("totalEmployees", employees.size());
        
        // Fill the report
        JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, parameters, dataSource);
        
        // Create directory if it doesn't exist
        String directoryPath = "generated-reports";
        Path path = Paths.get(directoryPath);
        if (!Files.exists(path)) {
            try {
                Files.createDirectories(path);
                System.out.println("Directory created: " + path.toAbsolutePath());
            } catch (Exception e) {
                throw new RuntimeException("Could not create directory: " + directoryPath, e);
            }
        }
        
        // Export to PDF
        String outputPath = directoryPath + "/EmployeeReport.pdf";
        JasperExportManager.exportReportToPdfFile(jasperPrint, outputPath);
        
        return "Report generated successfully at: " + outputPath + 
               " | Absolute path: " + Paths.get(outputPath).toAbsolutePath();
    }
    
    public byte[] generateReportAsBytes() throws FileNotFoundException, JRException {
        // Get employee data
        List<Employee> employees = employeeService.getAllEmployees();
        
        // Load the JRXML file
        File file = ResourceUtils.getFile("classpath:reports/employee_report.jrxml");
        JasperReport jasperReport = JasperCompileManager.compileReport(file.getAbsolutePath());
        
        // Create data source
        JRBeanCollectionDataSource dataSource = new JRBeanCollectionDataSource(employees);
        
        // Add parameters
        Map<String, Object> parameters = new HashMap<>();
        parameters.put("createdBy", "Spring Boot Application");
        parameters.put("totalEmployees", employees.size());
        
        // Fill the report and export to byte array
        JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, parameters, dataSource);
        return JasperExportManager.exportReportToPdf(jasperPrint);
    }
}