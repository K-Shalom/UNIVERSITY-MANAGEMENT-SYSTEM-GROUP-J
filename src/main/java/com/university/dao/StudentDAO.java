package com.university.dao;

import com.university.model.Student;
import java.util.List;

public interface StudentDAO {
    List<Student> findAll();

    Student findById(int id);

    void save(Student student);

    void update(Student student);

    void delete(int id);

    int count();
}
