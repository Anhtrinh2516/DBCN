package com.example.DBCN.service;

import com.example.DBCN.dto.request.UserCreationRequest;
import com.example.DBCN.entity.User;
import com.example.DBCN.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;

    public User createRequest(UserCreationRequest r){
        User user = new User();
        user.setUsername(r.getUsername());
        user.setPassword(r.getPassword());
        user.setFirstName(r.getFirstName());
        user.setLastName(r.getLastName());
        user.setDob(r.getDob());

        return userRepository.save(user);



    }
}
