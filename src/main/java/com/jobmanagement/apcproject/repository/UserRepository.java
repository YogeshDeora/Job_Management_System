package com.jobmanagement.apcproject.repository;


import com.jobmanagement.apcproject.model.Role;
import com.jobmanagement.apcproject.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    List<User> findByRole(Role role);
    Optional<User> findByEmail(String email);
}
