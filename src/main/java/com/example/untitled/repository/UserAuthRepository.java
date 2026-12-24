package com.example.untitled.repository;

import com.example.untitled.entity.UserAuth;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface UserAuthRepository extends JpaRepository <UserAuth, Long> {

    @Query(nativeQuery = true, value = "SELECT * FROM usersauth WHERE username = :name")
    Optional<UserAuth> findByUsername (@Param("name") String name);
}
