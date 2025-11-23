package com.nt.Data;

import lombok.Data;

@Data
public  class SearchParameters <T>{
	
	private  T Criteria;
	private  int pageNumber;
	private int pagesize;
	private  String sortField;
	private String sortOrder;
	
	 
	
	

}
