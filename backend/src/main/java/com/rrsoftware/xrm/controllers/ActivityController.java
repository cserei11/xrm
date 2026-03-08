package com.rrsoftware.xrm.controllers;

import com.rrsoftware.xrm.model.dtos.ActivityDto;
import com.rrsoftware.xrm.services.ActivityService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/activities")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class ActivityController {

    private final ActivityService activityService;

    @GetMapping("/partner/{partnerId}")
    public ResponseEntity<List<ActivityDto>> getActivitiesByPartner(@PathVariable Long partnerId) {
        return ResponseEntity.ok(activityService.getActivitiesByPartner(partnerId));
    }

    @PostMapping
    public ResponseEntity<ActivityDto> createActivity(@Valid @RequestBody ActivityDto activityDto) {
        ActivityDto createdActivity = activityService.createActivity(activityDto);
        return new ResponseEntity<>(createdActivity, HttpStatus.CREATED);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteActivity(@PathVariable Long id) {
        activityService.deleteActivity(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<ActivityDto> updateActivity(
        @PathVariable Long id,
        @Valid @RequestBody ActivityDto activityDto) {
        ActivityDto updatedActivity = activityService.updateActivity(id, activityDto);
        return ResponseEntity.ok(updatedActivity);
    }
}
