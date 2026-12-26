package com.bhoj.portfolio.beans;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.UUID;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.format.annotation.DateTimeFormat;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Document(collection="profile_views")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ProfileViews {
    @Id
    @Builder.Default
    private String id = UUID.randomUUID().toString();
    
    private double latitude;
    
    private double longitude;
    
    @NotNull
    private Long views;
    
    @NotNull
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate viewDate;
    
    @NotNull
    @DateTimeFormat(iso = DateTimeFormat.ISO.TIME)
    private LocalTime viewTime;

}
