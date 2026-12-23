package com.gnagoli.crm.domain;

import java.util.UUID;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public record User(@Id UUID id, String name, String email, String phone, String password){
	public User(String name, String email, String phone, String password){
		this(UUID.randomUUID(), name, email, phone, password);
	}
}

