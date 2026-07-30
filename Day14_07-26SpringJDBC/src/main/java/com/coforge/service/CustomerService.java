package com.coforge.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.coforge.entities.Customer;
import java.util.List;
import com.coforge.dao.CustomerDao;

@Service
public class CustomerService {

	@Autowired
	CustomerDao dao;
	public List<Customer> getAllCustomers() {
		return dao.getAllCustomers();
	}
	public int addCustomer(Customer customer) {
		return dao.addCustomer(customer);
	}
	public Customer getCustomerById(long cid) {
		return dao.getCustomerById(cid);
	}
	
	public int updateCustomer(Customer customer) {
		return dao.updateCusotmer(customer);
	}
	public int deleteCustomer(long cid)
	{
		return dao.deleteCustomer(cid);
	}

}
