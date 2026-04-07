package com.example.spring_boot_project_demo.prod_ready_features;

import com.example.spring_boot_project_demo.prod_ready_features.clients.EmployeeClient;
import com.example.spring_boot_project_demo.prod_ready_features.dto.EmployeeDTO;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;
import java.util.List;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

@SpringBootTest
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class ProdReadyFeaturesApplicationTests {

	@Autowired
	private EmployeeClient employeeClient;

	@Test

	@Order(3)
	void getAllEmployeesTest() {
		List<EmployeeDTO> employeeDTOList = employeeClient.getAllEmployees();
		System.out.println(employeeDTOList);
	}

	@Test
	@Order(2)
	void getEmployeeByIdTest() {
		EmployeeDTO employeeDTO = employeeClient.getEmployeeById(3L);
		System.out.println(employeeDTO);
	}

	@Test
	@Order(1)
	void createNewEmployeeTest() {
		EmployeeDTO employeeDTO = new EmployeeDTO(
				null,
				"Anuj",
				"anuj@gmail.com",
				28,
				LocalDate.of(2020, 12, 1),  // dateOfJoining — position 5
				true,                        // isActive      — position 6
				"USER",                      // role          — position 7
				5000.0                       // salary        — position 8
		);

		EmployeeDTO savedEmployeeDTO = employeeClient.createEmployee(employeeDTO);
		System.out.println("Created: " + savedEmployeeDTO);

		assertThat(savedEmployeeDTO).isNotNull();
		assertThat(savedEmployeeDTO.getName()).isEqualTo("Anuj");
		Long createdEmployeeId = savedEmployeeDTO.getId();
	}
}
