package com.wldpjt.springbootnew.homeser;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.wldpjt.springbootnew.studentreger;
import com.wldpjt.springbootnew.homerepo.reposity;

@Service
public class service {
    @Autowired
    private reposity repo;

    public void add(studentreger student) {
        repo.save(student);

    }

    public studentreger loginCheck(String username, String password) {
        return repo.findByUsernameAndPassword(username, password);

    }
}