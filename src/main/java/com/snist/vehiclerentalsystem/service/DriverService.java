package com.snist.vehiclerentalsystem.service;

import java.util.List;
import com.snist.vehiclerentalsystem.model.Driver;

public interface DriverService {

    Driver registerDriver(Driver driver);

    List<Driver> getAllDrivers();

    Driver getAvailableDriver();

    void blockDriver(long id);
}