package com.smartlibrary.library.repository;


import org.springframework.data.jpa.repository.JpaRepository;

import com.smartlibrary.library.entity.OTP;


public interface OTPRepository extends JpaRepository<OTP,Long>{

    OTP findByEmail(String email);

}