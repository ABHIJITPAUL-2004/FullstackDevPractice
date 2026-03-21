package com.klu.Skill_05_Autowiring;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Student {

    private int id;
    private String name;
    private String gender;

    @Autowired
    private Course course;

    public Student() {
        this.id = 101;
        this.name = "Kavi";
        this.gender = "Male";
    }

    public void display() {
        System.out.println("Student ID      : " + id);
        System.out.println("Student Name    : " + name);
        System.out.println("Gender          : " + gender);
        System.out.println("Certification ID: " + course.getId());
        System.out.println("Course Name     : " + course.getName());
        System.out.println("Completion Date : " + course.getDatefCompletion());
    }
}
