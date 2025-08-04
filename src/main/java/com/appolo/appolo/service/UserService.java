package com.appolo.appolo.service;




import com.appolo.appolo.entity.User;
import com.appolo.appolo.repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
	
	
	
    @Autowired
    private UserRepo userRepository;

   

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public User getUserById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

	public User registerUser(User user) {
		// TODO Auto-generated method stub
		return null;
	}
}
