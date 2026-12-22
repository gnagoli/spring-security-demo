package com.gnagoli.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.csrf.CookieCsrfTokenRepository;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

import com.gnagoli.crm.repository.CustomerRepository;

import java.util.List;

@Configuration
public class SecurityConfig {

	@Bean
	public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
		http
			.authorizeHttpRequests( auth -> auth
					.requestMatchers(HttpMethod.GET, "/").
					hasAuthority("SCOPE_read")
					.requestMatchers(HttpMethod.POST, "/").
					hasRole("ADMIN")
					.requestMatchers("/public/**").
					permitAll()
					.anyRequest().authenticated()
					);
		return http.build();
	}

	@Bean
	public SecurityFilterChain exploitFilterChain(HttpSecurity http) throws Exception {
		http.csrf(csrf -> csrf
				.csrfTokenRepository(CookieCsrfTokenRepository
					.withHttpOnlyFalse())
				.cors(cors -> cors.configurationSource(request -> {
					CorsConfiguration config = new CorsConfiguration();
					config.setAllowedOrigins(List.of("http://localhost:8080"));
					config.setAllowedMethods(List.of("GET","POST","PUT","DELETE"));
					return config;
				})));
		return http.build();
	}

	@Bean
	public UserDetailsService userDetailsService(CustomerRepository repository){
		return username-> repository.findByEmail(username)
			.map(customer -> User.withUsername(customer.email())
					.password(customer.password()) // Must be encoded (e.g., Bcrypt)
					.authorities("ROLE_USER")
					.orElseThrow(()-> new UsernameNotFoundException("User not found" + username )));
	}

}
