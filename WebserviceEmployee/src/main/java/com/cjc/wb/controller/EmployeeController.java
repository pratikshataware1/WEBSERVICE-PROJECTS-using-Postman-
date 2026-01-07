package com.cjc.wb.controller;



import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.cjc.wb.model.Employee;
import com.cjc.wb.service.EmpServicei;

@RestController
public class EmployeeController {
	
	@Autowired
	EmpServicei ei;
	
	@PostMapping("save")
	public Employee saveEmployee(@RequestBody Employee employee) {
		Employee emp=ei.saveEmployee(employee);
		return emp;

	}
	
	@GetMapping("getall")
	public List<Employee> getallData(){
	List<Employee>emp=	ei.getAllData();
		return  emp;
	
	}
	@DeleteMapping("deletebyid/{id}")
	public List<Employee> deleteByEmployeeId(@PathVariable("id")int id){
	     return  ei.deleteEmployee(id);
	     

		
	     
		
	}
	
	@PutMapping("edit")
	public Employee updateStudent(@RequestBody Employee emp) {
	Employee employee=	ei.updateEmployeeData(emp);
		return employee;
		
	}
	
	

}