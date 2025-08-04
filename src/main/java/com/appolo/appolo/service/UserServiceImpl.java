package com.appolo.appolo.service;

import com.appolo.appolo.entity.LoginRequest;
import com.appolo.appolo.entity.User;
import com.appolo.appolo.repository.UserRepo;
import com.appolo.appolo.service.UserService;
import com.appolo.appolo.Util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Optional;

@Service
public class UserServiceImpl extends UserService {
	
	private ArrayList<User> db = new ArrayList<>();
	
    @Autowired
    private UserRepo userRepository;

    @Autowired
    private JwtUtil jwtUtil;

    
    public User register(User user) {
        
        return userRepository.save(user);
    }

  
    public String login(LoginRequest request) {

        
        Optional<User> userOpt = userRepository.findByEmail(request.getEmail());

        if (userOpt.isPresent()) {
            User user = userOpt.get();

           
            if (user.getPassword().equals(request.getPassword())) {
                String token = jwtUtil.generateToken(user.getEmail());

              
                user.setToken(token);
                userRepository.save(user);

                return "token "+token + "userId" + user.getId();
            }
        }

        
        throw new RuntimeException("Email ya password galat hai");
    }
}
