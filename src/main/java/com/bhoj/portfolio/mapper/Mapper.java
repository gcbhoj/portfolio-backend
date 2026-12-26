package com.bhoj.portfolio.mapper;

import org.springframework.stereotype.Service;

import com.bhoj.portfolio.DTOs.ProfileViewsDTO;
import com.bhoj.portfolio.beans.ProfileViews;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor

public class Mapper {
	
	
	public ProfileViews mapProfileViewsDTO(ProfileViewsDTO views) {
		
		return ProfileViews.builder()
				.latitude(views.getLatitude())
				.longitude(views.getLongitude())
				.views(views.getViews())
				.viewDate(views.getViewDate())
				.viewTime(views.getViewTime())
				.build();
		
	}

}
