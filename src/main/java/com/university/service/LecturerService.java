package com.university.service;

import com.university.model.Lecturer;
import java.util.List;

public interface LecturerService {
    List<Lecturer> getAllLecturers();

    Lecturer getLecturerById(int id);

    void addLecturer(Lecturer lecturer);

    void updateLecturer(Lecturer lecturer);

    void deleteLecturer(int id);

    int getLecturerCount();
}
