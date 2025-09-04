package com.crio.coderhack.service;

import java.util.List;
import com.crio.coderhack.exception.UserAlreadyExistsException;
import com.crio.coderhack.exception.UserNotFoundException;
import com.crio.coderhack.model.User;
import com.crio.coderhack.repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepo userRepo;

    @Override
    public List<User> getAllUsers() {
        return userRepo.findAllByOrderByScoreAsc();
    }

    @Override
    public User getUserByID(String userId) {
        return userRepo.findById(userId)
        .orElseThrow(() -> new UserNotFoundException("User not found with id: " + userId));
    }

    @Override
    public User createUser(User user) {
        if(userRepo.existsById(user.getUserId())){
            throw new UserAlreadyExistsException("User with this ID already exists.");
        }
        return userRepo.save(user);
    }

    @Override
    public User updateScore(String userId, Integer newScore) {
        User user = getUserByID(userId);
        if(newScore < 0 || newScore >100){
            throw new IllegalArgumentException("Score must be between 0 and 100.");
        }
        user.setScore(newScore);
        updateBadges(user);
        return userRepo.save(user);
    }

    @Override
    public void deleteUser(String userId) {
        if(!userRepo.existsById(userId)){
            throw new UserNotFoundException("User not found with id: " + userId);
        }
        userRepo.deleteById(userId);
    }
    
    private void updateBadges(User user) {
        user.getBadges().clear();
        if (user.getScore() >= 60) {
            user.getBadges().add("CODE_MASTER");
        }
        if (user.getScore() >= 30) {
            user.getBadges().add("CODE_CHAMP");
        }
        if (user.getScore() >= 1) {
            user.getBadges().add("CODE_NINJA");
        }
    }
}
