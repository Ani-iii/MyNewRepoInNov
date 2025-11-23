package com.nt;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import com.nt.Entity.Student;
import com.nt.controller.StudentController;

@SpringBootApplication
public class SpringBootproCurdRepositryApplication {

	public static void main(String[] args) {
	ApplicationContext c=SpringApplication.run(SpringBootproCurdRepositryApplication.class, args);
	StudentController x=c.getBean(StudentController.class);
	Student s=new Student();
	s.setsId(12);
	s.setSname("anil");
	s.setsEmail("Gmail.com");
   String sss=x.saveStudent(s);
   System.out.println(sss);
	
	}

}
