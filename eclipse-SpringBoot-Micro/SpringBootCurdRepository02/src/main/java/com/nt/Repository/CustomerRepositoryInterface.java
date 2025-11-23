package com.nt.Repository;

import org.springframework.data.repository.CrudRepository;

import com.nt.Entity.Customer;

public interface CustomerRepositoryInterface extends CrudRepository<Customer, Integer> {
	

}
