package com.smartlibrary.library.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.smartlibrary.library.entity.User;
import com.smartlibrary.library.service.Authservice;
import com.smartlibrary.library.service.Otpservice;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private Authservice authservice;

    @Autowired
    private Otpservice otpService;

    @PostMapping("/verifyOTP")
    public String verifyOTP(@RequestParam String email,
            @RequestParam String otp) {
        return otpService.verifyOTP(email, otp);
    }

    @PostMapping("/register")
    public User register(@RequestBody User user) {
        return authservice.register(user);
    }

    @PostMapping("/login")
    public String login(@RequestBody User user) {

        return authservice.login(user);
    }

    @PostMapping("/generateOTP")
    public String generateOTP(@RequestParam String email) {

        return otpService.generateOTP(email);
    }

}
