package com.trtechapp.repository;

import  com.trtechapp.model.AppUser;
import java.util.Optional;

import lombok.NonNull;
import org.springframework.data.jpa.repository.JpaRepository;


public interface UserRepository extends JpaRepository<AppUser, Long> {

    Optional<AppUser> findByUsername(String username);

    @NonNull
    Optional<AppUser> findById(Long id);
    
}
