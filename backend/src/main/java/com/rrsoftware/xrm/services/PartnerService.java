package com.rrsoftware.xrm.services;

import com.rrsoftware.xrm.exceptions.ResourceNotFoundException;
import com.rrsoftware.xrm.model.dtos.PartnerDto;
import com.rrsoftware.xrm.model.entities.Partner;
import com.rrsoftware.xrm.repositories.PartnerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.OptimisticLockingFailureException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PartnerService {

    private final PartnerRepository partnerRepository;

    @Transactional(readOnly = true)
    public List<PartnerDto> getAllPartners() {
        return partnerRepository.findAll().stream()
            .map(this::mapToDto)
            .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public PartnerDto getPartnerById(Long id) {
        Partner partner = partnerRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Partner nem található ezzel az azonosítóval: " + id));
        return mapToDto(partner);
    }

    @Transactional
    public PartnerDto createPartner(PartnerDto dto) {
        Partner partner = mapToEntity(dto);
        Partner savedPartner = partnerRepository.save(partner);
        return mapToDto(savedPartner);
    }

    @Transactional
    public PartnerDto updatePartner(Long id, PartnerDto dto) {
        Partner existingPartner = partnerRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Partner nem található ezzel az azonosítóval: " + id));

        if (!existingPartner.getVersion().equals(dto.getVersion())) {
            throw new OptimisticLockingFailureException("A partner időközben módosult!");
        }

        existingPartner.setName(dto.getName());
        existingPartner.setTaxNumber(dto.getTaxNumber());
        existingPartner.setHeadquarters(dto.getHeadquarters());
        existingPartner.setStatus(dto.getStatus());
        existingPartner.setQualifications(dto.getQualifications());

        Partner updatedPartner = partnerRepository.save(existingPartner);
        return mapToDto(updatedPartner);
    }

    @Transactional
    public void deletePartner(Long id) {
        if (!partnerRepository.existsById(id)) {
            throw new ResourceNotFoundException("Partner nem található ezzel az azonosítóval: " + id);
        }
        partnerRepository.deleteById(id);
    }

    private PartnerDto mapToDto(Partner entity) {
        PartnerDto dto = new PartnerDto();
        dto.setId(entity.getId());
        dto.setName(entity.getName());
        dto.setTaxNumber(entity.getTaxNumber());
        dto.setHeadquarters(entity.getHeadquarters());
        dto.setStatus(entity.getStatus());
        dto.setQualifications(entity.getQualifications());
        dto.setVersion(entity.getVersion());
        return dto;
    }

    private Partner mapToEntity(PartnerDto dto) {
        Partner entity = new Partner();
        entity.setName(dto.getName());
        entity.setTaxNumber(dto.getTaxNumber());
        entity.setHeadquarters(dto.getHeadquarters());
        entity.setStatus(dto.getStatus());
        entity.setQualifications(dto.getQualifications());
        return entity;
    }
}
