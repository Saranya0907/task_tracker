package com.example.task_tracker.repository; import com.example.task_tracker.model.User; import org.springframework.data.jpa.repository.JpaRepository; import org.springframework.stereotype.Repository;
import java.util.Optional;
@Repository
public interface UserRepository extends JpaRepository<User, String> {
    // Find a user by employeeId (username)
    Optional<User> findByEmployeeId(String employeeId);
    // Optional: Find a user by name
    Optional<User> findByName(String name); }