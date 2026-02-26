package com.university.dao;

import com.university.model.Course;
import java.util.List;

public interface CourseDAO {
    List<Course> findAll();

    Course findById(int id);

    void save(Course course);

    void update(Course course);

    void delete(int id);

    int count();
}
