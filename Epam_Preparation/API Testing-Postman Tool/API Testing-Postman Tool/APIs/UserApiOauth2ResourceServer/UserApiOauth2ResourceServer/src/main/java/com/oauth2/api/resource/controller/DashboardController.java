package com.oauth2.api.resource.controller;

import java.util.List;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.oauth2.api.resource.dto.DashboardStatisticsResponse;
import com.oauth2.api.resource.dto.DepartmentSummaryResponse;
import com.oauth2.api.resource.dto.EmployeeGrowthResponse;
import com.oauth2.api.resource.dto.SalarySummaryResponse;
import com.oauth2.api.resource.service.DashboardService;

@RestController
@RequestMapping("/dashboard")
public class DashboardController {

    private final DashboardService dashboardService;

    public DashboardController(DashboardService dashboardService) {
        this.dashboardService = dashboardService;
    }

    @PreAuthorize("hasAnyRole('ADMIN','MANAGER')")
    @GetMapping("/statistics")
    public DashboardStatisticsResponse statistics() {

        return dashboardService.statistics();

    }
    
    @PreAuthorize("hasAnyRole('ADMIN','MANAGER')")
    @GetMapping("/department-summary")
    public List<DepartmentSummaryResponse> departmentSummary() {

        return dashboardService.departmentSummary();

    }
    
    
    @PreAuthorize("hasAnyRole('ADMIN','MANAGER')")
    @GetMapping("/salary-summary")
    public List<SalarySummaryResponse> salarySummary() {

        return dashboardService.salarySummary();

    }
    
    @PreAuthorize("hasAnyRole('ADMIN','MANAGER')")
    @GetMapping("/employee-growth")
    public List<EmployeeGrowthResponse> employeeGrowth() {

        return dashboardService.employeeGrowth();

    }
    
    

}