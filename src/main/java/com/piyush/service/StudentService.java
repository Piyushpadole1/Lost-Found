package com.piyush.service;

import com.piyush.entity.Student;

public interface StudentService {

	public Student findStudentById(Long id);
	public Student findStudentByEmail(String email);
	public Student createStudent(Student student);
	public Student updateStudent(Long id,Student student);
	public void deleteStudent(Long id);
	
}
