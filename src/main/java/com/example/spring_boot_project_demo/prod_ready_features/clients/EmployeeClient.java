package com.example.spring_boot_project_demo.prod_ready_features.clients;

import com.example.spring_boot_project_demo.prod_ready_features.dto.EmployeeDTO;

import java.util.List;

public interface EmployeeClient {

     List<EmployeeDTO> getAllEmployees();
     EmployeeDTO createEmployee(EmployeeDTO employee);
     EmployeeDTO getEmployeeById(Long id);
}
