package com.example.untitled.repository;

import com.example.untitled.entity.AutoPart;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface AutoPartRepository extends JpaRepository <AutoPart, UUID> {

    @Query(nativeQuery = true, value = ("SELECT at.*" +
                                        " FROM auto_part at JOIN auto a ON at.auto_id=a.id" +
                                        " WHERE at.name = :name AND a.brand = :brand"))
    Optional<AutoPart> findByNameAutoPart(@Param("name")String name,
                                          @Param("brand")String brand);

}
