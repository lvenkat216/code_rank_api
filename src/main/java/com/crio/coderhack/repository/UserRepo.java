package com.crio.coderhack.repository;

import java.util.List;
import com.crio.coderhack.model.User;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface UserRepo extends MongoRepository<User, String>{
    List<User> findAllByOrderByScoreAsc();
}
