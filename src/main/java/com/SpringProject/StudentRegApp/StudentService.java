package com.SpringProject.StudentRegApp;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class StudentService {
	@Autowired
	private StudentRepo repo;
	
	
	public void saveorUpdate(Student students) {
		repo.save(students);
	}


	public Iterable<Student> listAll() {
		return repo.findAll();
	}


	public void deleteStudent(String id) {
		repo.deleteById(id);
	}


	public Optional<Student> getStudentByID(String studentid) {
		return repo.findById(studentid);
	}

}
