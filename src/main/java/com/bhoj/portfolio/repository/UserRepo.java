package com.bhoj.portfolio.repository;
import org.springframework.data.mongodb.repository.MongoRepository;

import com.bhoj.portfolio.beans.User;

public interface UserRepo extends MongoRepository<User,String> {

}
