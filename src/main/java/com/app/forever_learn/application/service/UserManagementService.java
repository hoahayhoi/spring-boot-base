package com.app.forever_learn.application.service;

import com.app.forever_learn.domain.model.auth.User;
import com.app.forever_learn.domain.repository.UserRepository;
import com.app.forever_learn.domain.usecase.UserManagementUseCase;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

@Service
public class UserManagementService implements UserManagementUseCase {
    @Autowired
    private UserRepository userRepository;

    public List<User> getAllPendingUsers() {
        return Collections.emptyList();
    }

    public List<User> getAllApprovedUsers() {
        return Collections.emptyList();
    }

    public List<User> getAllRejectedUsers() {
        return Collections.emptyList();
    }

    public void approveUser(Long userId) {
        User user = userRepository.findById(userId).orElseThrow(() -> new RuntimeException("User not found"));
        // user.setStatus(UserStatus.APPROVED);
        userRepository.save(user);
    }

    public void rejectUser(Long userId, String rejectionReason) {
        User user = userRepository.findById(userId).orElseThrow(() -> new RuntimeException("User not found"));
        // user.setStatus(UserStatus.REJECTED);
        userRepository.save(user);
    }
}
