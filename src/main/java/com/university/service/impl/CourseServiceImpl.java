package com.university.service.impl;

import com.university.dao.CourseDAO;
import com.university.model.Course;
import com.university.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseServiceImpl implements CourseService {
    @Autowired
    private CourseDAO courseDAO;

    @Override
    public List<Course> getAllCourses() {
        return courseDAO.findAll();
    }

    @Override
    public Course getCourseById(int id) {
        return courseDAO.findById(id);
    }

    @Override
    public void addCourse(Course c) {
        courseDAO.save(c);
    }

    @Override
    public void updateCourse(Course c) {
        courseDAO.update(c);
    }

    @Override
    public void deleteCourse(int id) {
        courseDAO.delete(id);
    }

    @Override
    public int getCourseCount() {
        return courseDAO.count();
    }
}
