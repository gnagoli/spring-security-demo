package com.gnagoli.crm.service;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import java.util.UUID;

import com.gnagoli.crm.domain.Customer;

@Service
public class CustomerService {

	@PreAuthorize("hasRole('ADMIN') or hasAuthority('SCOPE_customer:write')")
	public void deleteCustomer(UUID id)
	{
		// method not yet implemented
	}

	@PreAuthorize("#customer.owner == authentication.name")
	public void updateCustomer(Customer customer)
	{
		// method not yet implemented
	}
}
