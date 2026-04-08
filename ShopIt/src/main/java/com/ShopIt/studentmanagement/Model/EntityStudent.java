package com.ShopIt.studentmanagement.Model;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import org.springframework.stereotype.Service;

import java.util.List;

@Getter
@Setter
public class EntityStudent {
    private long id; // setId() getId()
    private String name; // setName() getName()
    private int age;
    private double marks;
    public int course;
    private String email;


    public static List<EntityStudent> findAll() {
        return null;
    }
}



