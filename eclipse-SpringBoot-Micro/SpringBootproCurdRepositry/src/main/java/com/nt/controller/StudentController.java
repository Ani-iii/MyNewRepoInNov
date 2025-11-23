package com.nt.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.nt.Entity.Student;
import com.nt.service.StudentInterface;
@Controller
@ResponseBody
@RequestMapping("/api")
public class StudentController {
	@Autowired
	private StudentInterface  service;
	
	@GetMapping("/get")
	public String saveStudent(Student student) {
	
		
		return  service.saveStudent(); 
		
	}
}





