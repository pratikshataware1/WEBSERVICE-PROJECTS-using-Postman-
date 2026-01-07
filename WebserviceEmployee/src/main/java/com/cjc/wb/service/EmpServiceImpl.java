package com.cjc.wb.service;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.cjc.wb.model.Employee;
import com.cjc.wb.repository.EmpRepo;
@Service
public class EmpServiceImpl  implements EmpServicei{

	
	@Autowired
	EmpRepo er;
	
	@Override
	public Employee saveEmployee(Employee employee) {
		return er.save(employee);
	 	
 
	}

	@Override
	public List<Employee> getAllData() {
		List<Employee> emp=	er.findAll();
		return emp;
	}

	@Override
	public List<Employee> deleteEmployee(int id) {
	    er.deleteById(id);             
	    return er.findAll();           
	}

	@Override
	public Employee updateEmployeeData(Employee emp) {
	Employee employee=	er.save(emp);
		
		return employee;
	}

	
	
}

