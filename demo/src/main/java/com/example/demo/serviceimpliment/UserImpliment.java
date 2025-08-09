package com.example.demo.serviceimpliment;
import org.springframework.stereotype.Service;
import com.example.demo.service.UserService;

@Service
public class UserImpliment implements UserService {
	
	// @Autowired
	// private UserRepositories UserRepositories;

	@Override
	public String getConnection() {
	return "connected";
	}
	

	
}
