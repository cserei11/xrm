package com.rrsoftware.xrm.services;

import com.rrsoftware.xrm.model.dtos.AssigneeReportDto;
import com.rrsoftware.xrm.repositories.ActivityRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ReportService {

    private final ActivityRepository activityRepository;

    @Transactional(readOnly = true)
    public List<AssigneeReportDto> getAssigneeReport() {
        return activityRepository.getAssigneeReport();
    }
}
