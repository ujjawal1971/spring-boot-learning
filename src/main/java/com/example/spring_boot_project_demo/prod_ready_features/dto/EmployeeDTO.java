package com.example.spring_boot_project_demo.prod_ready_features.dto;



import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class EmployeeDTO {

    private Long id;
    private String name;
    private String email;
    private Integer age;
    private LocalDate dateOfJoining;  // ← moved up to match server
    @JsonProperty("isActive")         // ← add this — server has it
    private Boolean isActive;         // ← moved up to match server
    private String role;
    private Double salary;
}