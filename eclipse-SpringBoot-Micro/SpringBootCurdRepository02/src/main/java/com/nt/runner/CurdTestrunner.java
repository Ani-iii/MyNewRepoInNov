package com.nt.runner;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Service;

import com.nt.Entity.Customer;
import com.nt.Service.CustomerServiceInterface;
@Service
public class CurdTestrunner implements CommandLineRunner {
@Autowired
  private CustomerServiceInterface custService;
	@Override
	public void run(String... args) throws Exception {
		
		 Customer cust=new Customer();
		 cust.setCId(101);
		 cust.setCName("Anil");
		 cust.setCDetails("Hyderabad");
		 cust.setCBillAmount(12334.2);
		 
	String cust1=custService.CreateCustomerDeatils(cust);
		System.out.println(cust1); 
		
		List<Customer> list1=List.of(new Customer(102,"Anil","Hyderabad",12334.0) ,new Customer(103,"Ajay","beng",18736.88));
		
		
		String s=custService.CreateCustomerDeatils(cust);
		System.out.println(s);
		
	}
	 

}
