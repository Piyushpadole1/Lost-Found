package com.piyush.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.piyush.entity.Student;
import com.piyush.service.StudentService;

@RestController
public class StudentController {

	final private StudentService studentServ;
	
	public StudentController(StudentService studentServ) {
		this.studentServ=studentServ;
	}
	
	@GetMapping("/students/{id}")
	public Student getStudent(@PathVariable Long id) {
		return studentServ.findStudentById(id);
	}
}