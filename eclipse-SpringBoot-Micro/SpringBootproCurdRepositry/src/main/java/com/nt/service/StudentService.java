package com.nt.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nt.Entity.Student;
import com.nt.Repository.StudentRepository;
@Service
public class StudentService implements StudentInterface {
	
	@Autowired
private StudentRepository repo;


	
	@Override
	public String saveStudent() {
		Student s=new Student();
		
		s.setSname("anil");
		s.setsEmail("anilmungamuri200@gmail.com");

	Student save = repo.save(s);
		return save.getsId()+"id saved in db";
	}

}
