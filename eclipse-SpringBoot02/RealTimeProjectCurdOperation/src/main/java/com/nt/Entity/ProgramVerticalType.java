package com.nt.Entity;

import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

public class ProgramVerticalType {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name =" ProgramVerticalTypeId")
	private int programVerticalTypeId;

}
