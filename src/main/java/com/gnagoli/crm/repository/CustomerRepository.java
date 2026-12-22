package com.gnagoli.crm.repository;

import org.springframework.stereotype.Component;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class CustomerRepository implements Repository<Customer, UUID> {
	
	Map<UUID, Customer> customers = new ConcurrentHashMap<>();


	@override
	public Customer save(Customer entity){
		if(entity.id() == null ) {
			entity = new Customer(entity.name(), entity.email(), entity.phone());
		}
		customers.put(entity.id(),entity);
		return entity;
	}


	@override
	public Customer findById(UUID id) {
		return customers.get(id);
	}

	@override
	public Iterable<Customer> findAll() {
		return customers.values();
	}

	@override
	public void deleteById(UUID id){
		return customers.remove(id);
	}

}
