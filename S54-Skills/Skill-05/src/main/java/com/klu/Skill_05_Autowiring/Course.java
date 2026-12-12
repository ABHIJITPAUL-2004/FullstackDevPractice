package com.klu.Skill_05_Autowiring;

import org.springframework.stereotype.Component;

@Component
public class Course {

    private int id;
    private String name;
    private String datefCompletion;

    public Course() {
        this.id = 201;
        this.name = "Spring Framework";
        this.datefCompletion = "3 Months";
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDatefCompletion() {
        return datefCompletion;
    }
}
