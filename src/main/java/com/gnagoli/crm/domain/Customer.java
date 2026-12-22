package com.gnagoli.crm.domain;

import java.util.UUID;

@Entity
public record Customer(UUID id, String name, String email, String phone){

	public Customer(String name, String email, String phone){
		this(UUID.randomUUID(), name, email, phone);
	}
}

