package com.raghu.employeeservice.service.impl;

import com.raghu.employeeservice.dto.DepartmentDto;
import com.raghu.employeeservice.dto.EmpResponseDto;
import com.raghu.employeeservice.dto.EmployeeDto;
import com.raghu.employeeservice.entity.Employee;
import com.raghu.employeeservice.mapper.EmployeeMapper;
import com.raghu.employeeservice.repository.EmployeeRepository;
import com.raghu.employeeservice.service.ApiClient;
import com.raghu.employeeservice.service.EmployeeService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.logging.Logger;

@Service
@AllArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {

    private static final Logger LOGGER = Logger.getLogger(EmployeeServiceImpl.class.getName());
    private EmployeeRepository employeeRepository;
    //private final RestTemplate restTemplate;
    //private WebClient webClient;
    private ApiClient apiClient;


    @Override
    public Long addEmployee(EmployeeDto employeeDto) {
        Employee savedEmployee = employeeRepository.save(EmployeeMapper.mapToEmployee(employeeDto));
        return savedEmployee.getId();
    }

    @Override
    public EmployeeDto getEmployeeById(Long id) {
        Employee employee = employeeRepository.findById(id).orElseThrow(() -> new RuntimeException("Employee not found"));
        return EmployeeMapper.mapToEmployeeDto(employee);
    }

    @Override
    public EmpResponseDto getEmployee(Long id) {
        Employee employee = employeeRepository.findById(id).orElseThrow(() -> new RuntimeException("Employee not found"));
        EmployeeDto employeeDto = EmployeeMapper.mapToEmployeeDto(employee);
        //using RestTemplae
        //ResponseEntity<DepartmentDto> responseEntity = restTemplate.getForEntity("http://localhost:8080/api/v1/departments/getByDepartmentCode/" + employee.getDepartmentCode(), DepartmentDto.class);
        //DepartmentDto departmentDto = responseEntity.getBody();
        //using WebClient
      /*  DepartmentDto departmentDto=webClient.get()
                .uri("http://localhost:8080/api/v1/departments/getByDepartmentCode/"+employee.getDepartmentCode())
                .retrieve()
                .bodyToMono(DepartmentDto.class)
                .block();*/


        DepartmentDto departmentDto = apiClient.getDepartmentByCode(employeeDto.getDepartmentCode());
        return new EmpResponseDto(employeeDto,departmentDto);
    }
}
