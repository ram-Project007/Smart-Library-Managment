package com.smartlibrary.library.Controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.smartlibrary.library.service.Dashboardservice;

@RestController
@RequestMapping("/dashboard")
public class DashboardController {

    @Autowired
    private Dashboardservice dashboardService;

    @GetMapping
    public Map<String, Object> dashboard() {

        return dashboardService.getDashboard();
    }

}
