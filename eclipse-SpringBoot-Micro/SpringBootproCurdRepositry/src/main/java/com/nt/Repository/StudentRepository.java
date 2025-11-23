package com.nt.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;

import com.nt.Entity.Student;

public interface StudentRepository extends JpaRepository<Student, Integer> {
	
	

}
