package com.raghu.employeeservice.service;

import com.raghu.employeeservice.dto.EmpResponseDto;
import com.raghu.employeeservice.dto.EmployeeDto;

public interface EmployeeService {
    Long addEmployee(EmployeeDto employeeDto);
    EmployeeDto getEmployeeById(Long id);
    EmpResponseDto getEmployee(Long id);
}
