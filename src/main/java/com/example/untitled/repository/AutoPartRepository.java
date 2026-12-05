package com.example.untitled.repository;

import com.example.untitled.entity.AutoPart;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface AutoPartRepository extends JpaRepository <AutoPart, UUID> {

}
