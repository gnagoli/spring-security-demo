package com.gnagoli.crm.service;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import java.util.UUID;

import com.gnagoli.crm.domain.User;

@Service
public class UserService {

	@PreAuthorize("hasRole('ADMIN') or hasAuthority('SCOPE_customer:write')")
	public void deleteUser(UUID id)
	{
		// method not yet implemented
	}

	@PreAuthorize("#customer.owner == authentication.name")
	public void updateUser(User user)
	{
		// method not yet implemented
	}
}
