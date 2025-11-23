package com.nt.Service;

import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nt.Entity.Customer;
import com.nt.Repository.CustomerRepositoryInterface;

@Service
public class CustomerServiceImplementaion implements CustomerServiceInterface{
@Autowired
  private CustomerRepositoryInterface custRepo;
	
	@Override
	public String CreateCustomerDeatils(Customer cust) {
		System.out.println("Repo's InMemory Proxy class name::"+custRepo.getClass());
		System.out.println("Repo's InMemory Proxy class implemented interfaces::"+Arrays.toString(custRepo.getClass().getInterfaces()));
		System.out.println("Repo's InMemory Proxy class implemented Methods::"+Arrays.toString(custRepo.getClass().getMethods()));
		System.out.println("cust obj data::"+cust);
		return "created recard successFully"+ custRepo;
	}

	

	@Override
	public String CreateMutlipleCustomerDetails(Iterable<Customer> list) {
		custRepo.saveAll(list);
		return null;
	}

	
	}

	


