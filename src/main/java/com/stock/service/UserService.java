package com.stock.service;

import com.stock.constants.Constants;
import com.stock.exception.ResourceNotFoundException;
import com.stock.model.User;
import com.stock.repository.UserRepository;
import com.stock.security.services.SecurityUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class UserService {

    private final UserRepository userRepository;

    public User getUserByEmail(String email) {
        return userRepository.findByEmail(email).orElseThrow(() ->
                new ResourceNotFoundException(Constants.USER_NOT_FOUND));
    }

    public User getCurrentUser() {
        String email = SecurityUtils.getCurrentUserLogin().orElseThrow(() ->
                new ResourceNotFoundException(Constants.USER_NOT_FOUND));
        return getUserByEmail(email);
    }


}
