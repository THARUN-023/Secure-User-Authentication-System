package com.wldpjt.springbootnew;

import javax.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "studentreger")
@Data
@NoArgsConstructor
public class studentreger {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "username")
    private String username;

    @Column(name = "emailId")
    private String emailId;

    @Column(name = "password")
    private String password;
}