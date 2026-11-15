package com.storecontrol.backend.services.users;

import org.springframework.stereotype.Service;

import com.storecontrol.backend.models.users.User;
import com.storecontrol.backend.models.users.request.SignupUserRequest;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class OnboardingUseCase {

    private final UserService userService;
    private final VoluntaryService voluntaryService;

    @Transactional
    public User execute(SignupUserRequest request) {
        User user = userService.createUser(request);
        voluntaryService.createVoluntary(request.associationKey(), user);
        
        return user;
    }
    
}
