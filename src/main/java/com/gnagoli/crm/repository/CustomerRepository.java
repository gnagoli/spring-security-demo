package com.gnagoli.crm.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
import java.util.UUID;
import com.gnagoli.crm.domain.Customer;

public interface CustomerRepository extends JpaRepository<String, Customer> {
	Optional<Customer> findByEmail(String email);
}
