package com.example.cricketerCRUD.service;

import com.example.cricketerCRUD.entity.BCCIEntity;
import com.example.cricketerCRUD.repository.BcciRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Collections;

@Service
public class BcciService {
    @Autowired
    private BcciRepo repo;

    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        BCCIEntity member = repo.findByEmail(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));

        return new User(member.getEmail(), member.getPassword(),
                Collections.singletonList(new SimpleGrantedAuthority(member.getRoll())));
    }


    public void saveMember(BCCIEntity entry){
        repo.save(entry);
    }
}
