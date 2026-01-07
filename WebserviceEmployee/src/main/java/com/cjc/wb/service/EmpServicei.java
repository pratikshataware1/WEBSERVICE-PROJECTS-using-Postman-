package com.cjc.wb.service;

import java.util.List;

import com.cjc.wb.model.Employee;

public interface EmpServicei {

	Employee saveEmployee(Employee employee);

	List<Employee> getAllData();

	List<Employee> deleteEmployee(int id);

	Employee updateEmployeeData(Employee emp);

}
