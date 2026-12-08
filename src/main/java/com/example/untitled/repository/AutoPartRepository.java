package com.example.untitled.repository;

import com.example.untitled.entity.AutoPart;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface AutoPartRepository extends JpaRepository <AutoPart, UUID> {

}
