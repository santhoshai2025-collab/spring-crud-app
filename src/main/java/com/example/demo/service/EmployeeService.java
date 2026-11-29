package com.example.demo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.controller.EmployeeController;
import com.example.demo.entity.Employee;
import com.example.demo.repo.EmployeeRepo;

@Service
public class EmployeeService {

	private final EmployeeRepo empRepo;

	public EmployeeService( EmployeeRepo empRepo) {
		this.empRepo = empRepo;
	}

	public Employee saveEmployee(Employee emp) {
		return empRepo.save(emp);
	}

	public List<Employee> getAllEmployees() {
		List<Employee> listEmployees = empRepo.findAll();
		return listEmployees;
	}

	public Optional<Employee> getEmployeeById(Long id) {
		return empRepo.findById(id);
	}

	public Employee updateEmployee(Employee e, Long id) {

		Employee updatedEmployee = new Employee();
		updatedEmployee.setEmpId(id);
		updatedEmployee.setName(e.getName());
		updatedEmployee.setSalary(e.getSalary());
		empRepo.save(updatedEmployee);

		return updatedEmployee;
	}

	public void deleteEmp(Long id) {
		empRepo.deleteById(id);
	}

	public void deleteAllEmp() {
		empRepo.deleteAll();
	}

}