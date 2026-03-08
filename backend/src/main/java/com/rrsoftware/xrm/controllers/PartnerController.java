package com.rrsoftware.xrm.controllers;

import com.rrsoftware.xrm.model.dtos.PartnerDto;
import com.rrsoftware.xrm.services.PartnerService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/partners")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class PartnerController {

    private final PartnerService partnerService;

    @GetMapping
    public ResponseEntity<List<PartnerDto>> getAllPartners() {
        return ResponseEntity.ok(partnerService.getAllPartners());
    }

    @GetMapping("/{id}")
    public ResponseEntity<PartnerDto> getPartnerById(@PathVariable Long id) {
        return ResponseEntity.ok(partnerService.getPartnerById(id));
    }

    @PostMapping
    public ResponseEntity<PartnerDto> createPartner(@Valid @RequestBody PartnerDto partnerDto) {
        PartnerDto createdPartner = partnerService.createPartner(partnerDto);
        return new ResponseEntity<>(createdPartner, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<PartnerDto> updatePartner(
        @PathVariable Long id,
        @Valid @RequestBody PartnerDto partnerDto) {
        PartnerDto updatedPartner = partnerService.updatePartner(id, partnerDto);
        return ResponseEntity.ok(updatedPartner);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePartner(@PathVariable Long id) {
        partnerService.deletePartner(id);
        return ResponseEntity.noContent().build();
    }
}