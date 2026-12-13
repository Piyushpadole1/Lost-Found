package com.piyush.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.piyush.entity.Student;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
	
	public Optional<Student> findByEmail(String email);
	public List<Student> findByDepartment(String department);
	public List<Student>findByDepartmentAndYear(String department,Integer year);
	public List<Student> findByNameStartingWith(String prefix);
	public List<Student> findByNameContaining(String anyletter);
	public List<Student> findByYearGreaterThan(Integer year);
	public List<Student> findByYearLessThan(Integer year);
	public List<Student> findByYearBetween(Integer year1,Integer year2);
	public List<Student> findByOrderByNameAsc();
	public List<Student> findByOrderByNameDesc();
	public Optional<Student>findByName(String name);

}
