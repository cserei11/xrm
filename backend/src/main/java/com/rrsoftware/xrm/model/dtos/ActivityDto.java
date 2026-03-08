package com.rrsoftware.xrm.model.dtos;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class ActivityDto {
    private Long id;

    @NotBlank(message = "A tárgy megadása kötelező")
    private String subject;

    @NotBlank(message = "A típus megadása kötelező")
    private String type;

    private String description;

    @NotNull(message = "Az időtartam megadása kötelező")
    @Min(value = 1, message = "Az időtartamnak nagyobbnak kell lennie 0-nál")
    private Integer durationInMinutes;

    @NotBlank(message = "A felelős nevének megadása kötelező")
    private String assigneeName;

    @NotNull(message = "A partner azonosító megadása kötelező")
    private Long partnerId;

    private Long version;
}