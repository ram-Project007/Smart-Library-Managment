package com.smartlibrary.library.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.smartlibrary.library.entity.User;
import com.smartlibrary.library.repository.UserRepository;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

@Service
public class Authservice {

    @Autowired
    private UserRepository userRepo;
    @Autowired
    private HttpServletRequest request;

    public User register(User user) {
        return userRepo.save(user);
    }

    public String login(User user) {

        User dbUser = userRepo.findByEmail(user.getEmail());

        if (dbUser != null && dbUser.getPassword().equals(user.getPassword())) {

            // THIS PART LOGS USER INTO SPRING SECURITY
            UsernamePasswordAuthenticationToken auth
                    = new UsernamePasswordAuthenticationToken(
                            dbUser.getEmail(),
                            null,
                            List.of(new SimpleGrantedAuthority(dbUser.getRole()))
                    );

            SecurityContextHolder.getContext().setAuthentication(auth);
            HttpSession session = request.getSession(true);
            session.setAttribute("SPRING_SECURITY_CONTEXT", SecurityContextHolder.getContext());

            return "Login Successful";
        }

        return "Invalid Credentials";
    }

}
