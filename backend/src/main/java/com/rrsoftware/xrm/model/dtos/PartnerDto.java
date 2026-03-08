package com.rrsoftware.xrm.model.dtos;

import com.rrsoftware.xrm.model.enums.PartnerStatus;
import com.rrsoftware.xrm.model.enums.Qualification;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.Set;

@Data
public class PartnerDto {
    private Long id;

    @NotBlank(message = "A név megadása kötelező")
    private String name;

    @NotBlank(message = "Az adószám megadása kötelező")
    private String taxNumber;

    @NotBlank(message = "A székhely megadása kötelező")
    private String headquarters;

    @NotNull(message = "A státusz megadása kötelező")
    private PartnerStatus status;

    private Set<Qualification> qualifications;

    private Long version;
}
