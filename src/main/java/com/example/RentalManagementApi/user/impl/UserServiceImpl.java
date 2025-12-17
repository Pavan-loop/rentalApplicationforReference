package com.example.RentalManagementApi.user.impl;

import com.example.RentalManagementApi.errorHandling.UserNotFoundException;
import com.example.RentalManagementApi.user.User;
import com.example.RentalManagementApi.user.UserRepo;
import com.example.RentalManagementApi.user.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepo userRepo;

    @Override
    public User getUserByEmail(String email) {
        return userRepo.findByEmail(email)
                .orElseThrow(() -> new UserNotFoundException(email));
    }
}
