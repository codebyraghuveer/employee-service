package com.raghu.employeeservice.dto;

import lombok.*;

@AllArgsConstructor
@Setter
@Getter
@NoArgsConstructor
public class EmpResponseDto {

    private EmployeeDto employeeDto;
    private DepartmentDto departmentDto;
}
