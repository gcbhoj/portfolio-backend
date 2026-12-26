package com.bhoj.portfolio.service;

import com.bhoj.portfolio.DTOs.NormalResponse;
import com.bhoj.portfolio.DTOs.ProfileViewsDTO;

public interface ProfileViewsService {
	
	NormalResponse addNewProfileView(ProfileViewsDTO view);

}
