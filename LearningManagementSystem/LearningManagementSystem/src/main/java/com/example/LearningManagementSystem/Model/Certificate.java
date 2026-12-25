package com.example.LearningManagementSystem.Model;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDate;

@Data
@AllArgsConstructor
public class Certificate {


    @NotEmpty(message = "this blank should not be empty")
    private String id;

    @NotEmpty(message = "this blank should not be empty")
    private String courseId;

    @Size(min = 3, message = "name should be more than 3 characters")
    @NotEmpty(message = "this blank should not be empty")
    private String name;

    @Size(min = 3, message = "student name should be more than 3 characters")
    @NotEmpty(message = "this blank should not be empty")
    private String studentName;

    @Min(0)
    @Max(100)
    @NotNull(message = "this blank should not be empty")
    private int grade;

    @FutureOrPresent (message = "date should be in the future or in the past..")
    @NotNull(message = "this blank should not be empty")
    private LocalDate issueDate;

    @Pattern(regexp = "Active|Revoked")
    @NotEmpty(message = "this blank should not be empty")
    private String status;

    //todo maybe add ExpiryDate


}
