package com.example.demo.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Employee;
import com.example.demo.service.EmployeeService;

@RestController
@RequestMapping("/api/v1")
public class EmployeeController {
	

	private final EmployeeService empService;

	public EmployeeController(EmployeeService empService) {
		this.empService = empService;
	}
//
//	@PostMapping("/create")
//	public Employee createEmployee(@RequestBody Employee emp) {
//		System.out.println("Received: " + emp.getName() + " " + emp.getSalary());
//		return empService.saveEmployee(emp);
//	}
	
	@PostMapping("/create")
	public Employee createEmployee(@RequestBody Employee emp) {

	    System.out.println("Controller Hit");

	    return empService.saveEmployee(emp);
	}

	@GetMapping("/getAll")
	public List<Employee> getEmployees() {
		return empService.getAllEmployees();
	}

	@GetMapping("/{id}")
	public Optional<Employee> getEmpById(@PathVariable Long id) {
		return empService.getEmployeeById(id);
	}

	@PutMapping("/{id}")
	public Employee updateEmployee(@RequestBody Employee e, @PathVariable Long id) {
		return empService.updateEmployee(e, id);
	}

	@DeleteMapping("/{id}")
	public String delEmployee(@PathVariable Long id) {
		empService.deleteEmp(id);
		return "Employee id deleted -" +id;
	}

	@DeleteMapping
	public String deleteAll() {
		empService.deleteAllEmp();
		return "All Employees Deleted Succesfully";
	}
}