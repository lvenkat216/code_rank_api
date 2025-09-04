package com.crio.coderhack.service;

import java.util.List;
import com.crio.coderhack.model.User;

public interface UserService {
    List<User> getAllUsers();
    User getUserByID(String userId);
    User createUser(User user);
    User updateScore(String userId, Integer score);
    void deleteUser(String userId);
}
