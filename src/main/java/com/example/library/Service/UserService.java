package com.example.library.Service;
import com.example.library.Repo.UserRepo;
import com.example.library.User.UserEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {
    @Autowired
    UserRepo ur;
    public void savingUserInfo(UserEntity user) {
        ur.save(user);
    }
    public void updatingUserInfo(UserEntity user) {
        ur.save(user);
    }
    public Optional<UserEntity> gettingUserInfo(Integer id) {
        return ur.findById(id);
    }
    public Iterable<UserEntity> gettingAllUsers(){
        return ur.findAll();
    }
    public void deleteUser(Integer id){
        ur.deleteById(id);
    }
    public void deletingAllUsers(){
        ur.deleteAll();
    }
}
