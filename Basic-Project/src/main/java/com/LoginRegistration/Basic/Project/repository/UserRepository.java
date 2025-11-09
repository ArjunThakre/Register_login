package com.LoginRegistration.Basic.Project.repository;

import com.LoginRegistration.Basic.Project.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User,Long> {
    User findByUsername(String user);
}
