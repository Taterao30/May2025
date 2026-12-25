package com.oauth2.api.resource.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.oauth2.api.resource.dto.DashboardStatisticsResponse;
import com.oauth2.api.resource.dto.DepartmentSummaryResponse;
import com.oauth2.api.resource.dto.EmployeeGrowthResponse;
import com.oauth2.api.resource.dto.SalarySummaryResponse;
import com.oauth2.api.resource.repository.EmployeeRepository;

@Service
public class DashboardService {

    private final EmployeeRepository repository;

    public DashboardService(EmployeeRepository repository) {
        this.repository = repository;
    }

    public DashboardStatisticsResponse statistics() {

        return DashboardStatisticsResponse.builder()

                .totalEmployees(repository.count())

                .totalDepartments(repository.totalDepartments())

                .averageSalary(repository.averageSalary())

                .totalSalary(repository.totalSalary())

                .build();
    }

    
    public List<DepartmentSummaryResponse> departmentSummary() {

        return repository.departmentSummary()

                .stream()

                .map(result ->

                        DepartmentSummaryResponse.builder()

                                .department((String) result[0])

                                .totalEmployees((Long) result[1])

                                .build())

                .toList();

    }
    
    
    public List<SalarySummaryResponse> salarySummary() {

        return repository.salarySummary()

                .stream()

                .map(result ->

                        SalarySummaryResponse.builder()

                                .department((String) result[0])

                                .totalSalary((Double) result[1])

                                .build())

                .toList();

    }
    
    public List<EmployeeGrowthResponse> employeeGrowth() {

        return repository.employeeGrowth()

                .stream()

                .map(result -> EmployeeGrowthResponse.builder()

                        .month((String) result[0])

                        .totalEmployees(((Number) result[1]).longValue())

                        .build())

                .toList();

    }
    
    
}