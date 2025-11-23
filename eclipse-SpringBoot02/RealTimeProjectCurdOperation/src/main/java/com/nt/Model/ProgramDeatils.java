package com.nt.Model;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;

public class ProgramDeatils {

	private int id;
	@NotEmpty(message = "Program name is required")
	private String name;
	
	@NotEmpty(message = "Proogram not is required")
	@Size(max = 4,message = "program code must be between 1 to 4 charecters")
	private String code;
	
	

}
