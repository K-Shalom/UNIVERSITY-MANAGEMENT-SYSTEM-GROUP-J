package com.university.service.impl;

import com.university.dao.LecturerDAO;
import com.university.model.Lecturer;
import com.university.service.LecturerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LecturerServiceImpl implements LecturerService {
    @Autowired
    private LecturerDAO lecturerDAO;

    @Override
    public List<Lecturer> getAllLecturers() {
        return lecturerDAO.findAll();
    }

    @Override
    public Lecturer getLecturerById(int id) {
        return lecturerDAO.findById(id);
    }

    @Override
    public void addLecturer(Lecturer l) {
        lecturerDAO.save(l);
    }

    @Override
    public void updateLecturer(Lecturer l) {
        lecturerDAO.update(l);
    }

    @Override
    public void deleteLecturer(int id) {
        lecturerDAO.delete(id);
    }

    @Override
    public int getLecturerCount() {
        return lecturerDAO.count();
    }
}
