package com.snist.vehiclerentalsystem.service;

import com.snist.vehiclerentalsystem.model.User;
import com.snist.vehiclerentalsystem.model.Driver;

public interface AuthService {

    User loginUser(String email, String password);

    Driver loginDriver(String email, String password);
}