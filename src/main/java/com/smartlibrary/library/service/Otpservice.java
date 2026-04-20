package com.smartlibrary.library.service;

import java.time.LocalDateTime;
import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.smartlibrary.library.entity.OTP;
import com.smartlibrary.library.repository.OTPRepository;
import com.smartlibrary.library.repository.UserRepository;

@Service
public class Otpservice {

    @Autowired
    private OTPRepository otpRepo;
    @Autowired
    private UserRepository userRepo;

    public String generateOTP(String email) {

        Random random = new Random();

        int number = 100000 + random.nextInt(900000);

        String otp = String.valueOf(number);

        OTP o = new OTP();
        o.setEmail(email);
        o.setOtp(otp);
        o.setExpiryTime(LocalDateTime.now().plusMinutes(5));

        otpRepo.save(o);

        return otp;
    }

    public String verifyOTP(String email, String enteredOtp) {

        OTP otpEntity = otpRepo.findByEmail(email);

        if (otpEntity == null) {
            return "OTP is expired or not genrated";
        }
        String storedOtp = otpEntity.getOtp();

        if (storedOtp.equals(enteredOtp)) {
            otpRepo.delete(otpEntity);
            return "OTP Verified Successfully ";
        } else {
            int count = otpEntity.getAttemts() + 1;
            otpEntity.setAttemts(count);

            if (count >= 5) {
                userRepo.deleteByEmail(email);
                otpRepo.delete(otpEntity);
                return "User deleted after 5 wrong attempts ";
            }

            return "Invalid OTP  Attempts left: " + (2 - count);

        }
    }
}
