package com.siriwat.restapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.siriwat.restapi.entity.User;

public interface UserRepository extends JpaRepository<User, String> {

}
