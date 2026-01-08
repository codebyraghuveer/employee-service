package com.raghu.employeeservice.service;

import com.raghu.employeeservice.dto.DepartmentDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(url="http://localhost:8080",value = "DEPARTMENT-SERVICE")
public interface ApiClient {

    @GetMapping("/api/v1/departments/getByDepartmentCode/{departmentCode}")
    DepartmentDto getDepartmentByCode(@PathVariable String departmentCode);
}
