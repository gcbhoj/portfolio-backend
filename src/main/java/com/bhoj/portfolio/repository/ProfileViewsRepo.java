package com.bhoj.portfolio.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.bhoj.portfolio.beans.ProfileViews;

public interface ProfileViewsRepo extends MongoRepository <ProfileViews, String> {

}
