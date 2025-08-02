package com.example.library.Repo;
import com.example.library.User.UserEntity;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
@Repository
public interface UserRepo extends MongoRepository <UserEntity, Integer>{
}
