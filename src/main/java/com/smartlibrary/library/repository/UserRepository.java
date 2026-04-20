package com.smartlibrary.library.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.smartlibrary.library.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {

    User findByEmail(String email);

    void deleteByEmail(String email);
}
