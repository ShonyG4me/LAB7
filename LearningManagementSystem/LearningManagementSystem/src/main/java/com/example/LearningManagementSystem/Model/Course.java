package com.example.LearningManagementSystem.Model;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;


@Data
@AllArgsConstructor
public class Course {

    @NotEmpty(message = "this blank should not be empty")
    private String id;

    @Size(min = 5, max =30 , message = "title should be between 5-30 characters..")
    @NotEmpty(message = "this blank should not be empty")
    private String title;


    @Size(min = 4, max = 20, message = "instructor name should be between 4-29 characters..")
    @NotEmpty(message = "this blank should not be empty")
    private String instructor;


    @Pattern(regexp = "Beginner|Intermediate|Advanced")
    @NotEmpty(message = "this blank should not be empty")
    private String level;

    @Positive(message = "hours should be positive numbers")
    @NotNull(message = "this blanck should not be empty")
    private int hours;

    @PositiveOrZero(message = "price should be natural or zero")
    @NotNull(message = "this blank should not be empty")
    private double price;

    @PositiveOrZero(message = "capacity should be positive numbers or zero ")
    @NotNull(message = "this blank should not be empty")
    private int capacity;

    @PositiveOrZero(message = "enrolled should be positive numbers or zero ")
    @NotNull(message = "this blank should not be empty")
    private int enrolled;




}
