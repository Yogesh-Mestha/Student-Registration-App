package com.SpringProject.StudentRegApp;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@CrossOrigin(origins="*")
@RequestMapping("api/v1/student")
public class StudentController {
	
	@Autowired
	private  StudentService studentSer;
		
	@PostMapping("/save")
	private String saveStudent(@RequestBody Student students) {
		
		studentSer.saveorUpdate(students);
		
		return students.getId();
	}
	
	@GetMapping("/getAll")
	private Iterable<Student> getStudent() {		
		return studentSer.listAll();
	}
	
	@PutMapping("/edit/{id}")
	private Student update(@RequestBody Student student,@PathVariable(name="id")String id) {
		student.setId(id);
		studentSer.saveorUpdate(student);
		return student;
	}
	
	@DeleteMapping("/delete/{id}")
	private void deleteStudent(@PathVariable("id") String id) {
		studentSer.deleteStudent(id);
	}
	
	@RequestMapping("/search/{id}")
	private Optional<Student> getStudents(@PathVariable(name="id") String studentid) {
		return studentSer.getStudentByID(studentid);
	}
}
