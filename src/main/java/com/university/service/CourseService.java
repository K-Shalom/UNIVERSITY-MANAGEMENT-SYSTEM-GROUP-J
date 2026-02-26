package com.university.service;

import com.university.model.Course;
import java.util.List;

public interface CourseService {
    List<Course> getAllCourses();

    Course getCourseById(int id);

    void addCourse(Course course);

    void updateCourse(Course course);

    void deleteCourse(int id);

    int getCourseCount();
}
