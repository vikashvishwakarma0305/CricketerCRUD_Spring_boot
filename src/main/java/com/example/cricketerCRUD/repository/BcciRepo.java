package com.example.cricketerCRUD.repository;

import com.example.cricketerCRUD.entity.BCCIEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface BcciRepo extends JpaRepository<BCCIEntity,String> {

    Optional<BCCIEntity> findByEmail(String s);
}