package com.app.forever_learn.domain.usecase;

import com.app.forever_learn.domain.model.auth.User;

import java.util.List;

public interface UserManagementUseCase {
    List<User> getAllPendingUsers();

    List<User> getAllApprovedUsers();

    List<User> getAllRejectedUsers();

    void approveUser(Long userId);

    void rejectUser(Long userId, String rejectionReason);
}
