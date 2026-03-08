package com.rrsoftware.xrm.services;

import com.rrsoftware.xrm.exceptions.BusinessRuleException;
import com.rrsoftware.xrm.exceptions.ResourceNotFoundException;
import com.rrsoftware.xrm.model.dtos.ActivityDto;
import com.rrsoftware.xrm.model.entities.Activity;
import com.rrsoftware.xrm.model.entities.Partner;
import com.rrsoftware.xrm.model.enums.PartnerStatus;
import com.rrsoftware.xrm.repositories.ActivityRepository;
import com.rrsoftware.xrm.repositories.PartnerRepository;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ActivityService {

    private final ActivityRepository activityRepository;
    private final PartnerRepository partnerRepository;

    @Transactional(readOnly = true)
    public List<ActivityDto> getActivitiesByPartner(Long partnerId) {
        return activityRepository.findAllByPartnerId(partnerId).stream()
            .map(this::mapToDto)
            .collect(Collectors.toList());
    }

    @Transactional
    public ActivityDto createActivity(ActivityDto dto) {
        Partner partner = partnerRepository.findById(dto.getPartnerId())
            .orElseThrow(() -> new ResourceNotFoundException("Partner nem található ezzel az azonosítóval: " + dto.getPartnerId()));

        if (partner.getStatus() == PartnerStatus.INACTIVE) {
            throw new BusinessRuleException("Inaktív partnerhez nem lehet új tevékenységet rögzíteni!");
        }

        Activity activity = mapToEntity(dto, partner);
        Activity savedActivity = activityRepository.save(activity);
        return mapToDto(savedActivity);
    }

    @Transactional
    public void deleteActivity(Long id) {
        if (!activityRepository.existsById(id)) {
            throw new ResourceNotFoundException("Tevékenység nem található ezzel az azonosítóval: " + id);
        }
        activityRepository.deleteById(id);
    }

    @Transactional
    public ActivityDto updateActivity(Long id, ActivityDto dto) {
        Activity existingActivity = activityRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Tevékenység nem található ezzel az azonosítóval: " + id));

        if (existingActivity.getPartner().getStatus() == PartnerStatus.INACTIVE) {
            throw new BusinessRuleException("Inaktív partner tevékenysége nem módosítható!");
        }

        existingActivity.setSubject(dto.getSubject());
        existingActivity.setType(dto.getType());
        existingActivity.setDescription(dto.getDescription());
        existingActivity.setDurationInMinutes(dto.getDurationInMinutes());
        existingActivity.setAssigneeName(dto.getAssigneeName());

        Activity updatedActivity = activityRepository.save(existingActivity);
        return mapToDto(updatedActivity);
    }

    private ActivityDto mapToDto(Activity entity) {
        ActivityDto dto = new ActivityDto();
        dto.setId(entity.getId());
        dto.setSubject(entity.getSubject());
        dto.setType(entity.getType());
        dto.setDescription(entity.getDescription());
        dto.setDurationInMinutes(entity.getDurationInMinutes());
        dto.setAssigneeName(entity.getAssigneeName());
        dto.setPartnerId(entity.getPartner().getId());
        dto.setVersion(entity.getVersion());
        return dto;
    }

    private Activity mapToEntity(ActivityDto dto, Partner partner) {
        Activity entity = new Activity();
        entity.setSubject(dto.getSubject());
        entity.setType(dto.getType());
        entity.setDescription(dto.getDescription());
        entity.setDurationInMinutes(dto.getDurationInMinutes());
        entity.setAssigneeName(dto.getAssigneeName());
        entity.setPartner(partner);
        return entity;
    }
}
