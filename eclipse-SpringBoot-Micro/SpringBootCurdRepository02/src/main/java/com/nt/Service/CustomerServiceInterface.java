package com.nt.Service;

import java.util.List;

import com.nt.Entity.Customer;

public interface CustomerServiceInterface {
	
	public  String CreateCustomerDeatils(Customer cust);
	public String CreateMutlipleCustomerDetails(Iterable<Customer> list);//For crud Repository
    
	

	
}
