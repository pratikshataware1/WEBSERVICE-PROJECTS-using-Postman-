package edu.cjc.app.servicei;

import java.util.List;

import edu.cjc.app.model.Student;

public interface StudentServicei {

public 	Student saveEmployee(Student student);

public List<Student> getAllData();

public List<Student> deleteEmployee(int id);

public Student updateEmployeeData(Student stu);

}
