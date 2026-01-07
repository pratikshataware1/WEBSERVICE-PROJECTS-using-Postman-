package com.cjc.wb.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.cjc.wb.model.Employee;

@Repository
public interface EmpRepo extends JpaRepository<Employee, Integer> {

}
