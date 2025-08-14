package com.cwh.user.service.Service;

import java.util.List;

import com.cwh.user.service.Entity.User;

public interface UserService {

	// create user
	User saveUser(User user);
	
	//get all users
	List<User> getAllUser();
	
	// single user in given userId
	User getUser(String userId);
	
}
