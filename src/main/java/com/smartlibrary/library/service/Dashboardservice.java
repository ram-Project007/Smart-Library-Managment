package com.smartlibrary.library.service;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.smartlibrary.library.repository.BookRepository;
import com.smartlibrary.library.repository.IssueRepository;
import com.smartlibrary.library.repository.UserRepository;

@Service
public class Dashboardservice {

    @Autowired
    private BookRepository bookRepo;

    @Autowired
   private UserRepository userRepo;

    @Autowired
    private IssueRepository issueRepo;

    public Map<String,Object> getDashboard(){

        Map<String,Object> map=new HashMap<>();

        map.put("TotalBooks",bookRepo.count());
        map.put("Users",userRepo.count());
        map.put("IssuedBooks",issueRepo.count());

        return map;
    }

}