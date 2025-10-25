package com.app.userservice.Repository;

import com.app.userservice.Model.User;
import org.springframework.data.jpa.repository.JpaRepository;


public interface UserRepository extends JpaRepository<User, Long> {
    User findUserByEmail(String email);

    boolean existsByEmail(String email);

    boolean existsByUsername(String username);

    User findUserByUsername(String username);
}
