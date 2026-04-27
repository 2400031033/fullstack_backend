package com.klu.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.klu.entity.User;

public interface UserRepo extends JpaRepository<User, Integer> {
    User findByEmailAndPass(String email, String pass);
}