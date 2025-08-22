package com.example.cricketerCRUD.controller;

import com.example.cricketerCRUD.entity.BCCIEntity;
import com.example.cricketerCRUD.entity.CricketerEntity;
import com.example.cricketerCRUD.exception.CricketerNotFound;
import com.example.cricketerCRUD.service.BcciService;
import com.example.cricketerCRUD.service.CricketerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
public class CricketerController {

    private CricketerService cricketerService;
    private BcciService bcciService;

    @Autowired
    public CricketerController(CricketerService cricketerService, BcciService bcciService){
        this.cricketerService = cricketerService;
        this.bcciService = bcciService;
    }

    @PostMapping("/set-bcci-member")
    public ResponseEntity<?> setBcciMember(@RequestBody BCCIEntity entry){
        bcciService.saveMember(entry);
        return new ResponseEntity<>(HttpStatus.CREATED);
    }

    @PostMapping("/set-cricketer-entry")
    public ResponseEntity<CricketerEntity> setCricketerData(@RequestBody CricketerEntity entry){
       return new ResponseEntity<>(cricketerService.saveData(entry), HttpStatus.CREATED);
    }
    @GetMapping("/get-data-by-id/{id}")
    public ResponseEntity<CricketerEntity> getCricketerDataById(@PathVariable long id){
        Optional<CricketerEntity> cricketerEntity = cricketerService.getData(id);
        CricketerEntity getData= cricketerEntity.orElseThrow(()-> new CricketerNotFound("CricketerNotFound "+ id));;
        return new ResponseEntity<CricketerEntity>(getData,HttpStatus.OK);
    }
    @GetMapping("/getAllData")
    public ResponseEntity<List<CricketerEntity>> getAllData(){
        List<CricketerEntity> getAllCricketData = cricketerService.getCricketerData();
       return new ResponseEntity<>(getAllCricketData,HttpStatus.OK);
    }
    @PutMapping("/updateDetails/{id}")
    public ResponseEntity<CricketerEntity>updateById(@PathVariable Long id, @RequestBody CricketerEntity newEntry){
        Optional<CricketerEntity> cricketerEntity = cricketerService.updateEntry(id,newEntry);

        CricketerEntity updatedData= cricketerEntity.get();
        return new ResponseEntity<>(updatedData,HttpStatus.OK);
    }
    @DeleteMapping("/delete-by-id/{id}")
    public String deleteById(@PathVariable long id){
        return cricketerService.delete(id);
    }

}
