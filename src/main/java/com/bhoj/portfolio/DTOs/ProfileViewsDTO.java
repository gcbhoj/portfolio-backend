
package com.bhoj.portfolio.DTOs;

import java.time.LocalDate;
import java.time.LocalTime;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Schema(description = "Data required to record a portfolio profile view")
public class ProfileViewsDTO {

    @Schema(description = "Latitude of the visitor", example = "43.7315")
    private double latitude;

    @Schema(description = "Longitude of the visitor", example = "-79.7624")
    private double longitude;

    @NotNull(message = "Views field cannot be null")
    @PositiveOrZero(message = "Views cannot be negative")
    @Schema(description = "Number of views", example = "1")
    private Long views;

    @NotNull(message = "View date cannot be null")
    @Schema(
        description = "Date when the profile was viewed",
        example = "2026-12-26"
    )
    private LocalDate viewDate;

    @NotNull(message = "View time cannot be null")
    @Schema(
        description = "Time when the profile was viewed",
        example = "14:30:00"
    )
    private LocalTime viewTime;
}
