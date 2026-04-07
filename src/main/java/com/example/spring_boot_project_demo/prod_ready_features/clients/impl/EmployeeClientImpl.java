package com.example.spring_boot_project_demo.prod_ready_features.clients.impl;

import com.example.spring_boot_project_demo.prod_ready_features.advice.ApiResponse;
import com.example.spring_boot_project_demo.prod_ready_features.clients.EmployeeClient;
import com.example.spring_boot_project_demo.prod_ready_features.dto.EmployeeDTO;
import com.example.spring_boot_project_demo.prod_ready_features.exceptions.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.http.client.ClientHttpResponse;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.http.client.ClientHttpResponse;

import java.util.List;
@Service
@RequiredArgsConstructor
public class EmployeeClientImpl implements EmployeeClient {

    @Autowired
    private final RestClient restClient;
   public  List<EmployeeDTO> getAllEmployees() {


       try{
           ApiResponse<List<EmployeeDTO>> employeeResponse = restClient
                   .get()
                   .uri("employees")
                   .retrieve()
                   .onStatus(HttpStatusCode::is4xxClientError,(req,res) ->{
                       throw new ResourceNotFoundException("Employee not found");
                   })
                   .body(new ParameterizedTypeReference<ApiResponse<List<EmployeeDTO>>>() {});
           return employeeResponse.getData();
       }catch(Exception e){
            throw new ResourceNotFoundException("Employee not found");
       }

   }

    public EmployeeDTO createEmployee(EmployeeDTO employee) {
        try {
            ResponseEntity<ApiResponse<EmployeeDTO>> employeeDTOResponseEntity = restClient
                    .post()
                    .uri("/employees")
                    .body(employee)
                    .retrieve()
                    .onStatus(HttpStatusCode::is4xxClientError, (request, res) -> {
                        String body = new String(res.getBody().readAllBytes());
                        System.out.println("STATUS: " + res.getStatusCode());
                        System.out.println("BODY:   " + body);
                        throw new ResourceNotFoundException("Unable to create employee");
                    })
                    .toEntity(new ParameterizedTypeReference<ApiResponse<EmployeeDTO>>() {});

            ApiResponse<EmployeeDTO> responseBody = employeeDTOResponseEntity.getBody();
            if (responseBody == null) throw new RuntimeException("Empty response body");
            return responseBody.getData();

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

   public EmployeeDTO getEmployeeById(Long id) {

        try{
            ApiResponse<EmployeeDTO> employeeDTOApiResponse = restClient.get()
                    .uri("employees/{employeeId}",id)
                    .retrieve()
                    .onStatus(HttpStatusCode::is4xxClientError,(req,res) ->{
                        throw new ResourceNotFoundException("Employee not found");
                    })
                    .body(new ParameterizedTypeReference<ApiResponse<EmployeeDTO>>() {
                    });
            return employeeDTOApiResponse.getData();
        }catch(Exception e){
            throw new RuntimeException(e);
        }

   }
}
