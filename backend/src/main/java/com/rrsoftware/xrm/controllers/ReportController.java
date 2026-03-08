package com.rrsoftware.xrm.controllers;

import com.rrsoftware.xrm.model.dtos.AssigneeReportDto;
import com.rrsoftware.xrm.services.ReportService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/reports")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class ReportController {

    private final ReportService reportService;

    @GetMapping("/assignees")
    public ResponseEntity<List<AssigneeReportDto>> getAssigneeReport() {
        return ResponseEntity.ok(reportService.getAssigneeReport());
    }
}