package com.test;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.test.Entities.student;

public interface StudentRepo extends JpaRepository<student, Integer>{
	List<student> findByAge(int age);
	List<student> findByName(String name);
}
