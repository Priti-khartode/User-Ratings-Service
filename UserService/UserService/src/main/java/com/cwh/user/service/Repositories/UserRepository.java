package com.cwh.user.service.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cwh.user.service.Entity.User;

public interface UserRepository extends JpaRepository<User,String> {

}
