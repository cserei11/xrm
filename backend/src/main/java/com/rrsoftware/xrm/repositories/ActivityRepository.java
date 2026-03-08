package com.rrsoftware.xrm.repositories;

import com.rrsoftware.xrm.model.dtos.AssigneeReportDto;
import com.rrsoftware.xrm.model.entities.Activity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ActivityRepository extends JpaRepository<Activity, Long> {
    List<Activity> findAllByPartnerId(Long partnerId);

    @Query("SELECT new com.rrsoftware.xrm.model.dtos.AssigneeReportDto(" +
        "a.assigneeName, " +
        "SUM(a.durationInMinutes), " +
        "COUNT(DISTINCT a.partner.id)) " +
        "FROM Activity a " +
        "GROUP BY a.assigneeName")
    List<AssigneeReportDto> getAssigneeReport();
}
