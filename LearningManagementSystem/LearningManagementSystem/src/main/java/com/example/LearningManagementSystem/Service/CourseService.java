package com.example.LearningManagementSystem.Service;

import com.example.LearningManagementSystem.Model.Course;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class CourseService {
    private final ArrayList<Course> courses = new ArrayList<>();

    //find course by id
    public Course findById(String id){
        for (Course course : courses){
            if (course.getId().equalsIgnoreCase(id)){
                return course;
            }
        }return null;
    }

    //get courses
    public ArrayList<Course> getCourses(){
    return courses;
    }

    //add course
    public int addCourse (Course course){
       if (findById(course.getId()) != null){
           return 0;
       }
       if (course.getEnrolled()> course.getCapacity()){
           return 1;
       }
       courses.add(course);
       return 2;
    }

    //update course
    public int updateCourse (String id, Course course){
        for (int i = 0; i < courses.size(); i++) {
            if (courses.get(i).getId().equalsIgnoreCase(id)) {
                if (!course.getId().equalsIgnoreCase(id)) {
                    return 1;
                }
                if (course.getEnrolled() > course.getCapacity()) {
                    return 2;
                }
                courses.set(i, course);
                return 3;
            }
        }
        return 0;
    }

    //Delete course
    public boolean deleteCourse(String id){
        for (int i= 0; i < courses.size(); i++){
            if (courses.get(i).getId().equalsIgnoreCase(id)){
                courses.remove(i);
                return true;
            }
        }return false;
    }

    //------------------------

    //Enroll a student
    public int enroll(String id){
       Course course = findById(id);

       if (course == null){
           return 0;
       }
       if (course.getEnrolled() >= course.getCapacity()){
           return 1;
       }
       course.setEnrolled(course.getEnrolled()+1);
        return 2;
    }

    //get Courses by level
    public ArrayList<Course> getByLevel(String level){
        ArrayList<Course> result = new ArrayList<>();
        for (Course course : courses){
            if (course.getLevel().equalsIgnoreCase(level)){
                result.add(course);
            }
        }return result;
    }

    //get Courses by max price
    public ArrayList<Course> getByMaxPrice(double maxPrice){
        ArrayList<Course> result = new ArrayList<>();
        for (Course course : courses){
            if (course.getPrice() <= maxPrice){
                result.add(course);
            }
        }return result;
    }

    //Discount a course
    public int discount (String id, int precent){
        Course course = findById(id);
        if (course == null){
            return 0;
        }
        if (precent <1 || precent > 100){
            return 1;
        }
        course.setPrice(course.getPrice() * (100 - precent)/100);
        return 2;
    }
}