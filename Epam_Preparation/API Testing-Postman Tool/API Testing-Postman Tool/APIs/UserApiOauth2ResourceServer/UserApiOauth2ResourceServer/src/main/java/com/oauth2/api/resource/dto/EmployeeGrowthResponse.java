package com.oauth2.api.resource.dto;

import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeGrowthResponse {

    private String month;

    private Long totalEmployees;

}