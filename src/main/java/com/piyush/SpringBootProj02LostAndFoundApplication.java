package com.piyush;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.piyush.entity.Item;
import com.piyush.entity.ItemCategory;
import com.piyush.entity.ItemType;
import com.piyush.entity.Student;
import com.piyush.repository.ItemRepository;
import com.piyush.repository.StudentRepository;
import com.piyush.service.StudentServiceImpl;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.boot.CommandLineRunner;

@SpringBootApplication
public class SpringBootProj02LostAndFoundApplication {
//implements CommandLineRunner {
//	private final ItemRepository itemrepo;
//	private final StudentRepository studentrepository;
//	private final StudentService studentServ;
//	public SpringBootProj02LostAndFoundApplication (StudentRepository studentrepository,ItemRepository itemrepo,StudentService studentServ) {
//		this.studentrepository=studentrepository;
//		this.itemrepo=itemrepo;
//		this.studentServ=studentServ;
//	}
	public static void main(String[] args) {
		SpringApplication.run(SpringBootProj02LostAndFoundApplication.class, args);
	}
}
//	@Override
//	public void run(String... args) throws Exception {
//		Student student = new Student();
//		student.setName("Piyush");
//		student.setEmail("piyushpadole1432@gmail.com");
//		student.setPhone("8766830550");
//		student.setStudentId("GCOEN36");
//		student.setDepartment("Computer Science");
//		student.setYear(4);
//		studentrepository.save(student);
//		
//		Student s2 = new Student();
//		s2.setName("Ananya");
//		s2.setEmail("ananyakhadse1432@gmail.com");
//		s2.setPhone("9850770976");
//		s2.setStudentId("GNIT36");
//		s2.setDepartment("Computer Science(Data Science)");
//		s2.setYear(4);
//		studentrepository.save(s2);
		
//		List<Student>list=new ArrayList<>();
//		list=studentrepository.findAll();
//		for(Student s : list) {
//			System.out.println(s);
//		}
//		
//		Optional<Student> opt=studentrepository.findById(1L);
//		if(opt.isEmpty()) {
//			System.out.println("Student Not Found");
//		}
//		else {
//		System.out.println(opt.get());
//		}
//		
//		Student s2 = new Student();
//		s2.setName("Khushi");
//		s2.setEmail("Khushieee1432@gmail.com");
//		s2.setPhone("9876543210");
//		s2.setStudentId("PUNE36");
//		s2.setDepartment("MBA");
//		s2.setYear(1);
//		studentrepository.save(s2);
		
//		studentrepository.deleteById(102L);
		
//		Optional<Student> student=studentrepository.findById(52L);
//		if(student.isEmpty()) {
//			System.out.println("Student not found");
//		}
//		else {
//			Student s = student.get();
//			s.setPhone("8766830550");
//			studentrepository.save(s);
//		}
		
//		Optional<Student>student=studentrepository.findByEmail("piyushpadole1432@gmail.com");
//		if(student.isEmpty()) {
//			System.out.println("Student not found");
//		}
//		else {
//			System.out.println(student.get());
//		}
		
//		List<Student>list=studentrepository.findByDepartment("Computer Science(Data Science)");
//		for(Student s : list) {
//			System.out.println(s);
//		}
		
//		List<Student>list=studentrepository.findByDepartmentAndYear("Computer Science",4);
//		for(Student s : list) {
//			System.out.println(s);
//		}
	
//		List<Student>list=studentrepository.findByNameStartingWith("An");
//	
//		for(Student s : list) {
//			System.out.println(s);
//		}
		
//		List<Student>list=studentrepository.findByNameContaining("y");
//		
//		for(Student s : list) {
//			System.out.println(s);
//		}
		
//		Student s1 = new Student();
//		s1.setName("Manaswi");
//		s1.setEmail("manaswi1432@gmail.com");
//		s1.setPhone("8766830550");
//		s1.setStudentId("GCOEN35");
//		s1.setDepartment("Computer Science");
//		s1.setYear(2);
//		studentrepository.save(s1);
//		
//		Student s2 = new Student();
//		s2.setName("Shraddha");
//		s2.setEmail("shraddha1234@gmail.com");
//		s2.setPhone("7878454512");
//		s2.setStudentId("JCOETY36");
//		s2.setDepartment("Computer Technology");
//		s2.setYear(3);
//		studentrepository.save(s2);
		
//		List<Student>list=studentrepository.findByYearGreaterThan(2);
//		List<Student>list2=studentrepository.findByYearLessThan(4);
//		List<Student>list3=studentrepository.findByYearBetween(2,3);
//		System.out.println("_______________________________________________________________________________________________");
//		for(Student s : list) {
//			System.out.println(s);
//		}
//		System.out.println("_______________________________________________________________________________________________");
//		for(Student s : list2) {
//			System.out.println(s);
//		}
//		System.out.println("_______________________________________________________________________________________________");
//		for(Student s : list3) {
//			System.out.println(s);
//		}
//		System.out.println("_______________________________________________________________________________________________");
//		
//    	System.out.println("_______________________________________________________________________________________________");
//		List<Student>list= studentrepository.findByOrderByNameAsc();
//		for(Student s : list) {
//			System.out.println(s);
//		}
//    	System.out.println("_______________________________________________________________________________________________");
//
//    	List<Student>list2=studentrepository.findByOrderByNameDesc();
//    	for(Student s : list2) {
//			System.out.println(s);
//		}
//    	System.out.println("_______________________________________________________________________________________________");
		
//		
//		Optional<Student>opt=studentrepository.findByEmail("ananyakhadse1432@gmail.com");
//		if(opt.isEmpty()) {
//			System.out.println("Student Not Found");
//		}
//		else {
//			Student s = opt.get();
//			Item it=new Item();
//			it.setTitle("Black Wallet");
//			it.setDescription("Black Lather Wallet with College Id=GCOEN36");
//			it.setCategory(ItemCategory.WALLET);
//			it.setType(ItemType.FOUND);
//			it.setLocation("Outside the Library");
//			it.setEventDate(LocalDate.now());
//			it.setReportedBy(s);
//			itemrepo.save(it);
//		}

//		
//		Optional<Student> opt=studentrepository.findByEmail("ananyakhadse1432@gmail.com");
//		if(opt.isEmpty()) {
//			System.out.println("Student not found");
//		}else {
//			Student s=opt.get();
//			List<Item>list=s.getReportedItems();
//			for(Item i : list) {
//				System.out.println(i);
//			}
//		}
//		studentServ.testRelationship();
//	}
//
//}
