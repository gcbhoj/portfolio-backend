package com.bhoj.portfolio.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import com.bhoj.portfolio.DTOs.NormalResponse;
import com.bhoj.portfolio.DTOs.ProfileViewsDTO;
import com.bhoj.portfolio.serviceImpl.ProfileViewsServiceImpl;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;

@Controller
@AllArgsConstructor
@RequestMapping("/api/v1/profileViews")
@Tag(name = "Profile Views", description = "Tracing Profile Views")

public class ProfileViewsController {
	
	private final ProfileViewsServiceImpl viewService;
	
    @PostMapping
    @Operation(
        summary = "Add a new profile view",
        description = "Records a new visit to the portfolio profile"
    )
    public ResponseEntity<NormalResponse> addNewView(
            @Valid @RequestBody ProfileViewsDTO view) {

        NormalResponse response = viewService.addNewProfileView(view);

        return ResponseEntity.status(response.getStatusCode())
                .body(response);
    }

}
