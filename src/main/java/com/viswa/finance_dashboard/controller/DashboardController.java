package com.viswa.finance_dashboard.controller;

import com.viswa.finance_dashboard.service.DashboardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/dashboard")
public class DashboardController {
    @Autowired
    private DashboardService service;

    @GetMapping("/category")
    public Map<String, Double> categorySummary() {
        return service.getCategorySummary();
    }
}