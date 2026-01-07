package edu.cjc.app.controller;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import edu.cjc.app.model.Student;
import edu.cjc.app.servicei.StudentServicei;
@RestController
public class StudentController {

	@Autowired
	StudentServicei si;
	
	@PostMapping("save")
	public Student saveEmployee(@RequestBody Student student) {
		Student stu=si.saveEmployee(student);
		return stu;

	}
	@GetMapping("getall")
	public List<Student> getallData(){
	List<Student>stu=si.getAllData();
		return  stu;
	
	}
	@DeleteMapping("deletebyid/{id}")
	public List<Student> deleteByStudentId(@PathVariable("id")int id){
	     return  si.deleteEmployee(id);

	}
	@PutMapping("edit")
	public Student updateStudent(@RequestBody Student stu) {
	Student student=si.updateEmployeeData(stu);
		return student;
		
	}

}
