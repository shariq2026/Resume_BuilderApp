package com.Shariq.Resume_Builder.repository;

import com.Shariq.Resume_Builder.documents.User;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;
public interface UserRepository extends MongoRepository<User,String> {
    Optional<User> findByEmail(String email);
   Boolean existsByEmail(String email);
}
