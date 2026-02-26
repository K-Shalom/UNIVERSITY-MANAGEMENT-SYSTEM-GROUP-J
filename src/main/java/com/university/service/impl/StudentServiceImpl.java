package com.university.service.impl;

import com.university.dao.StudentDAO;
import com.university.model.Student;
import com.university.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentServiceImpl implements StudentService {
    @Autowired
    private StudentDAO studentDAO;

    @Override
    public List<Student> getAllStudents() {
        return studentDAO.findAll();
    }

    @Override
    public Student getStudentById(int id) {
        return studentDAO.findById(id);
    }

    @Override
    public void addStudent(Student s) {
        studentDAO.save(s);
    }

    @Override
    public void updateStudent(Student s) {
        studentDAO.update(s);
    }

    @Override
    public void deleteStudent(int id) {
        studentDAO.delete(id);
    }

    @Override
    public int getStudentCount() {
        return studentDAO.count();
    }
}
