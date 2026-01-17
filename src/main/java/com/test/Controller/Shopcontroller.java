package com.test.Controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.test.StudentRepo;
import com.test.Entities.student;
import com.test.Services.ShopServices;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/students")
public class Shopcontroller {
	
	@Autowired
	StudentRepo studentRepo;
	
	List<student> ls = new ArrayList<student>(); 
	
	@Autowired
	ShopServices services;
	
	@GetMapping("/student")
	student getStudent() {
		return services.getStudent();
	}
	
	@GetMapping("/studentname")
	String getStudentName() {
		return services.getName();
	}
	
	@GetMapping("/allstudents")
	List<student> allStudents(){
		return studentRepo.findAll();
	}
	
	@PostMapping("/addstudent")
	student addStudent (@RequestBody student obj) {
		return studentRepo.save(obj);
		
	}
	
	@GetMapping("/studentByAge/{age}")
	List<student> getStudentByAge(@PathVariable int age) {
		
		List<student> students = studentRepo.findByAge(age);
		
		return studentRepo.findByAge(age);
		
	}
}


















