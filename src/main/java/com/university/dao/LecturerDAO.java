package com.university.dao;

import com.university.model.Lecturer;
import java.util.List;

public interface LecturerDAO {
    List<Lecturer> findAll();

    Lecturer findById(int id);

    void save(Lecturer lecturer);

    void update(Lecturer lecturer);

    void delete(int id);

    int count();
}
