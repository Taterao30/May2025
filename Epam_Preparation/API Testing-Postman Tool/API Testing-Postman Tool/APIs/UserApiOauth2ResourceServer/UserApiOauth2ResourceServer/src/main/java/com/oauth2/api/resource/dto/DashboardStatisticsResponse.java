package com.oauth2.api.resource.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DashboardStatisticsResponse {

    private Long totalEmployees;

    private Long totalDepartments;

    private Double averageSalary;

    private Double totalSalary;

}