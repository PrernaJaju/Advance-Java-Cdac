package com.app.model;
import lombok.Data;

@Data
public class Course {

    private int courseId;
    private String courseName;
    private String courseDuration;
    private double fees;

    
}