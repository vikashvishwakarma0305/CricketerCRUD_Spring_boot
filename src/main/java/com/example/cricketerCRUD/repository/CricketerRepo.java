package com.example.cricketerCRUD.repository;

import com.example.cricketerCRUD.entity.BCCIEntity;
import com.example.cricketerCRUD.entity.CricketerEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CricketerRepo extends JpaRepository<CricketerEntity,Long> {


}

