package com.bhoj.portfolio.serviceImpl;

import org.springframework.stereotype.Service;

import com.bhoj.portfolio.DTOs.NormalResponse;
import com.bhoj.portfolio.DTOs.ProfileViewsDTO;
import com.bhoj.portfolio.beans.ProfileViews;
import com.bhoj.portfolio.mapper.Mapper;
import com.bhoj.portfolio.repository.ProfileViewsRepo;
import com.bhoj.portfolio.service.ProfileViewsService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor

public class ProfileViewsServiceImpl implements ProfileViewsService {
	
	private final ProfileViewsRepo viewsRepo;
	
	private final Mapper mapper;

	@Override
	public NormalResponse addNewProfileView(ProfileViewsDTO view) {
		
		ProfileViews views = mapper.mapProfileViewsDTO(view);
		
		ProfileViews savedView = viewsRepo.save(views);	
		
		if(savedView.getId() == null) {
			
			return NormalResponse.builder()
					.statusCode(500)
					.message("Unable to Save view")
					.build();
			
		}
		return NormalResponse.builder()
				.statusCode(200)
				.message("View Saved Successfully")
				.build();
		
		
	}

}
