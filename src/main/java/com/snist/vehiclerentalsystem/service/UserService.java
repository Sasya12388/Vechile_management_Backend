package com.snist.vehiclerentalsystem.service;

import java.util.List;
import com.snist.vehiclerentalsystem.model.User;

public interface UserService {

    User register(User user);

    List<User> getAllUsers();

    User getUserById(long id);

    void deleteUser(long id);
    
    User login(String email, String password);
}