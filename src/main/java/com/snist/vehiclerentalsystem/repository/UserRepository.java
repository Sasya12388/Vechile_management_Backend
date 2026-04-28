package com.snist.vehiclerentalsystem.repository;

import java.util.Optional;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.snist.vehiclerentalsystem.model.User;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    // Find user by email (for login)
    Optional<User> findByEmail(String email);

    // Check duplicate email
    boolean existsByEmail(String email);

    // Get users by role (USER / ADMIN)
    List<User> findByRole(String role);
    

}