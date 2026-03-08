package com.rrsoftware.xrm.model.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AssigneeReportDto {
    private String assigneeName;
    private Long totalMinutes;
    private Long uniquePartnersCount;
}