package com.example.demothymeleaf.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.example.demothymeleaf.model.User;

@Repository
public interface UserRepository extends CrudRepository<User, Long> {

}