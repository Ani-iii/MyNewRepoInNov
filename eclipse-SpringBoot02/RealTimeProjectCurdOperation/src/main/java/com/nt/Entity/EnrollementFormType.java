package com.nt.Entity;

import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

public class EnrollementFormType {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "EnrollementFormTypeId")
	private int enrollementFormTypeId;

}
