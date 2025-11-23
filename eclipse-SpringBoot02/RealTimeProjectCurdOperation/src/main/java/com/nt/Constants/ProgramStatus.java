package com.nt.Constants;

import com.fasterxml.jackson.annotation.JsonCreator;

import lombok.Getter;
import lombok.ToString;

@Getter
@ToString
public enum ProgramStatus {
	ACTIVE("active"),
	
	EXPIRED("Expired"),
	
	PENDING("Pending");
	
	

	/*
	 * static block to  get status
	 * @param status
	 * ParamStatus  status
	 */
	@JsonCreator
	public static ProgramStatus forStatus(String status){
		 for(ProgramStatus programStatus : values()) {
			 if (programStatus.getStatus().equalsIgnoreCase(status)) {
			}		 
		 }
		return null;
	} 
	//initialize the status property
	private String status;

	
	 //initialize the program status
	ProgramStatus (String status){
		this.status=status;
	}
}
