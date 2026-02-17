package com.wldpjt.springbootnew.homerepo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.wldpjt.springbootnew.studentreger;

public interface reposity extends JpaRepository<studentreger, String> {

    studentreger findByUsernameAndPassword(String username, String password);

}
