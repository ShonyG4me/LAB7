package com.example.LearningManagementSystem.Controller;

import com.example.LearningManagementSystem.Api.ApiResponse;
import com.example.LearningManagementSystem.Model.Course;
import com.example.LearningManagementSystem.Service.CourseService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/v1/course")
@RequiredArgsConstructor
public class CourseController {
    private final CourseService courseService;

    //get course
    @GetMapping("/get")
    public ResponseEntity<?> getCourses(){
        return ResponseEntity.status(200).body(courseService.getCourses());
    }
    //add course
    @PostMapping("/add")
    public ResponseEntity<?> addCourse (@RequestBody @Valid Course course, Errors errors){
        if (errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }
        int result = courseService.addCourse(course);
        if (result == 0){
            return  ResponseEntity.status(400).body(new ApiResponse("id already exists"));
        }
        if (result == 1){
            return  ResponseEntity.status(400).body(new ApiResponse("enrolled exceed capacity"));

        }
         return  ResponseEntity.status(200).body(new ApiResponse("course added"));

    }

    //update course
    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateCourse (@PathVariable String id, @RequestBody @Valid Course course, Errors errors){
        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }
        int result = courseService.updateCourse(id, course);
        if (result == 0) {
            return ResponseEntity.status(400).body(new ApiResponse("Course not found"));
        }
        if (result == 1) {
            return ResponseEntity.status(400).body(new ApiResponse("id cannot be changed"));
        }
        if (result == 2) {
            return ResponseEntity.status(400).body(new ApiResponse("enrolled exceeds capacity"));
        }
        return ResponseEntity.status(200).body(new ApiResponse("Course updated"));
    }


    //Delete course
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteCourse(@PathVariable String id) {
    if (courseService.deleteCourse(id)){
        return ResponseEntity.status(200).body(new ApiResponse("Course deleted"));
    }
        return ResponseEntity.status(400).body(new ApiResponse("Course not found"));
    }

    //------------------------
    //Enroll a student
    @PutMapping("/enroll/{id}")
    public ResponseEntity<?> enroll (@PathVariable String id) {
    int result = courseService.enroll(id);
    if (result == 0 ) {
        return ResponseEntity.status(400).body(new ApiResponse("Course not found"));
    }
        if (result == 1) {
            return ResponseEntity.status(400).body(new ApiResponse("Course is full"));
        }
        return ResponseEntity.status(200).body(new ApiResponse("Student enrolled"));
    }

    //get Courses by level
    @GetMapping("/level/{level}")
    public ResponseEntity<?> getByLevel(@PathVariable String level) {
        return ResponseEntity.status(200).body(courseService.getByLevel(level));
    }

    //get Courses by max price
    @GetMapping("/price/{maxPrice}")
    public ResponseEntity<?> getByMaxPrice(@PathVariable double maxPrice) {
        return ResponseEntity.status(200).body(courseService.getByMaxPrice(maxPrice));
    }

    //Discount a course
    @PutMapping("/discount/{id}/{percent}")
    public ResponseEntity<?> discount(@PathVariable String id, @PathVariable int percent) {
        int result = courseService.discount(id, percent);
        if (result == 0){
            return ResponseEntity.status(400).body(new ApiResponse("Course not found"));
        }
        if (result == 1) {
            return ResponseEntity.status(400).body(new ApiResponse("percent must be between 1 and 100"));
        }
        return ResponseEntity.status(200).body(new ApiResponse("Discount applied"));
    }}


