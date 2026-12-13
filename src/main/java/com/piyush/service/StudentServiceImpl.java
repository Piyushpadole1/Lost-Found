package com.piyush.service;


import java.util.Optional;

import org.springframework.stereotype.Service;

import com.piyush.entity.Student;
import com.piyush.exception.StudentNotFoundException;
import com.piyush.repository.StudentRepository;

@Service
public class StudentServiceImpl implements StudentService{

	final private StudentRepository studentRepo;
	public StudentServiceImpl(StudentRepository studentRepo) {
		this.studentRepo=studentRepo;
	}
	@Override
	public Student findStudentById(Long id) {
		Optional<Student>st=studentRepo.findById(id);
		if(st.isEmpty()) {
			throw new StudentNotFoundException("Student not found");
		}else {
			Student s = st.get();
			return s;
		}
	}
	@Override
	public Student findStudentByEmail(String email) {
		Optional<Student>st=studentRepo.findByEmail(email);
		if(st.isEmpty()) {
			 throw new StudentNotFoundException("Student not Found");
		}else {
			Student s = st.get();
			return s;
		}
	}
	@Override
	public Student createStudent(Student student) {
		return studentRepo.save(student);
	}
	@Override
	public Student updateStudent(Long id, Student student) {
		Student s = studentRepo.findById(id).orElseThrow(()->new StudentNotFoundException("Student Not Found"));
		s.setName(student.getName());
		s.setEmail(student.getEmail());
		s.setPhone(student.getPhone());
		s.setDepartment(student.getDepartment());
		s.setYear(student.getYear());
		return studentRepo.save(s);
	}
	@Override
	public void deleteStudent(Long id) {
		Optional<Student>st=studentRepo.findById(id);
		if(st.isEmpty()) {
			throw new StudentNotFoundException("Student not available to delete");
		}else {
			studentRepo.deleteById(id);
		}
	}
	
	
}
