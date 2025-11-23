package com.nt.Data;

import java.io.Serializable;

import com.nt.Constants.ProgramStatus;

import lombok.Data;

@Data
public class ProgramSearchCriteria implements SearchCriteria,Serializable {

	private String name;
	private String programCod;
	private ProgramStatus programStatus;
	
	  
}  


