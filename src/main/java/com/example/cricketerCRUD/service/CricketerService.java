package com.example.cricketerCRUD.service;

import com.example.cricketerCRUD.entity.CricketerEntity;
import com.example.cricketerCRUD.repository.CricketerRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CricketerService {

    private CricketerRepo repo;
    @Autowired
    public CricketerService(CricketerRepo repo){
        this.repo= repo;
    }

    public CricketerEntity saveData(CricketerEntity entry){
        if (entry.getCricket_id() != null && repo.existsById(entry.getCricket_id())) {
            return repo.save(entry); // update
        } else {
            entry.setCricket_id(null);
            return repo.save(entry);
        }
    }
   public Optional<CricketerEntity> getData(long Id){
        return repo.findById(Id);
   }
   public List<CricketerEntity> getCricketerData(){
        return repo.findAll();
   }

   public Optional<CricketerEntity> updateEntry (Long id, CricketerEntity newEntry){

       Optional<CricketerEntity>existing =repo.findById(id);
       if (existing.isPresent()) {
           CricketerEntity entry = existing.get();
           entry.setCricketer_name(newEntry.getCricketer_name());
           entry.setCountry(newEntry.getCountry());
           entry.setSpecialization(newEntry.getSpecialization());
           repo.save(entry);
           return repo.findById(id);

       }else {
           return Optional.empty();
       }
    }
    public String delete(long Id){
         repo.deleteById(Id);
         return "Delete successfully";
    }

}
