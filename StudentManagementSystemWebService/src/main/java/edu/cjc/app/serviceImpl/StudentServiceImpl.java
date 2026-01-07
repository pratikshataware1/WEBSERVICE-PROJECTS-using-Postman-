package edu.cjc.app.serviceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import edu.cjc.app.model.Student;
import edu.cjc.app.repository.StudentRepo;
import edu.cjc.app.servicei.StudentServicei;

@Service
public class StudentServiceImpl implements StudentServicei {
	@Autowired
	StudentRepo sr;

	@Override
	public Student saveEmployee(Student student) {
	return	sr.save(student);	
	}

	@Override
	public List<Student> getAllData() {
		return  sr.findAll();
	}

	@Override
	public List<Student> deleteEmployee(int id) {
	sr.deleteById(id);
	return sr.findAll();
	}

	@Override
	public Student updateEmployeeData(Student stu) {
		Student student = sr.save(stu);
		
		return student;
	}
	

}
