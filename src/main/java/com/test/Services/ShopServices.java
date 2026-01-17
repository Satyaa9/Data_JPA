package com.test.Services;

import org.springframework.stereotype.Service;

import com.test.Entities.student;

@Service
public class ShopServices {
	public student getStudent() {
		return new student(25,"satish");
	}
	public String getName() {
		return "shubham";
	}

}
