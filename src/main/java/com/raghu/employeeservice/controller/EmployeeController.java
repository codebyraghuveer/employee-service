package com.raghu.employeeservice.controller;

import com.raghu.employeeservice.dto.EmpResponseDto;
import com.raghu.employeeservice.dto.EmployeeDto;
import com.raghu.employeeservice.service.EmployeeService;
import lombok.AllArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@AllArgsConstructor
@RequestMapping("/api/v1/employees")
public class EmployeeController {

    private EmployeeService employeeService;
    private final static Logger LOGGER = LoggerFactory.getLogger(EmployeeController.class);

    @PostMapping("/create")
    public ResponseEntity<?> mapToEmployeeDto(@RequestBody EmployeeDto employeeDto) {
        Long empId = employeeService.addEmployee(employeeDto);
        LOGGER.info("Employee Added Successfully, Employee Id: " + empId);
        return ResponseEntity.status(HttpStatus.CREATED).body(empId);
    }

    @GetMapping("/get/{id}")
    public ResponseEntity<?> getEmployeeById(@PathVariable Long id) {
        EmployeeDto employeeDto = employeeService.getEmployeeById(id);
        LOGGER.info("Employee Get Successfully, Employee Id: " + employeeDto.getFirstName());
        return ResponseEntity.ok(employeeDto);
    }

    @GetMapping("/getEmpWithDept/{id}")
    public ResponseEntity<?> getEmployeeByIdWithDept(@PathVariable Long id) {
        EmpResponseDto empResponseDto = employeeService.getEmployee(id);
        return ResponseEntity.ok(empResponseDto);
    }
}
