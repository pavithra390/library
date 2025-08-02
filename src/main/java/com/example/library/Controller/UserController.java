package com.example.library.Controller;
import com.example.library.Service.UserService;
import com.example.library.User.UserEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
public class UserController {
    @Autowired
    UserService us;

    @PostMapping(value="/storingUserInfo")
    public String addingUserInfo(@RequestBody UserEntity user) {
        us.savingUserInfo(user);
        return "Info added successfully";
    }
    @PutMapping(value="/updatingUserInfo")
    //http://localhost:1989/updatingUserInfo
    public String updatingRecord(@RequestBody UserEntity user){
        us.updatingUserInfo(user);
        return "Info Update Successfully";
    }
    @GetMapping(value="/gettingUserInfo/{user_id}")
    //http://localhost:1989/gettingUserInfo/47
    public Optional<UserEntity> gettingUserInfo(@PathVariable("user_id")Integer id){
        return us.gettingUserInfo(id);
    }
    @GetMapping(value="/gettingAllRecords")
    //http://localhost:1989/gettingAllRecords
    public Iterable<UserEntity> gettingAllRecordgettingAllUsers(){
        return us.gettingAllUsers();
    }
    @DeleteMapping("/deleteParticularUser/{user_id}")
    //http://localhost:1989/deleteParticularUser/47
    public String deletingParticularUser(@PathVariable("user_id") Integer id){
        us.deleteUser(id);
        return "User deleted successfully";
    }
    @DeleteMapping("/deletingAllUsers")
    //http://localhost:1989/deletingAllUsers
    public String deleteAllRecords(){
        us.deletingAllUsers();
        return "All users deleted successfully";
    }


}
