package com.university.dao.impl;

import com.university.dao.LecturerDAO;
import com.university.model.Lecturer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class LecturerDAOImpl implements LecturerDAO {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    private final RowMapper<Lecturer> rowMapper = (rs, rowNum) -> {
        Lecturer l = new Lecturer();
        l.setId(rs.getInt("id"));
        l.setFirstName(rs.getString("first_name"));
        l.setLastName(rs.getString("last_name"));
        l.setEmail(rs.getString("email"));
        l.setPhone(rs.getString("phone"));
        l.setDepartmentId(rs.getInt("department_id"));
        l.setDepartmentName(rs.getString("dept_name"));
        l.setSpecialization(rs.getString("specialization"));
        Object hd = rs.getObject("hire_date");
        l.setHireDate(hd != null ? hd.toString() : "");
        return l;
    };

    private static final String SELECT_WITH_DEPT = "SELECT l.*, d.name AS dept_name FROM lecturers l " +
            "LEFT JOIN departments d ON l.department_id = d.id ";

    @Override
    public List<Lecturer> findAll() {
        return jdbcTemplate.query(SELECT_WITH_DEPT + "ORDER BY l.last_name", rowMapper);
    }

    @Override
    public Lecturer findById(int id) {
        List<Lecturer> r = jdbcTemplate.query(
                SELECT_WITH_DEPT + "WHERE l.id=?", rowMapper, id);
        return r.isEmpty() ? null : r.get(0);
    }

    @Override
    public void save(Lecturer l) {
        jdbcTemplate.update(
                "INSERT INTO lecturers (first_name, last_name, email, phone, department_id, specialization, hire_date) VALUES (?,?,?,?,?,?,?)",
                l.getFirstName(), l.getLastName(), l.getEmail(), l.getPhone(),
                l.getDepartmentId() == 0 ? null : l.getDepartmentId(),
                l.getSpecialization(),
                (l.getHireDate() == null || l.getHireDate().isEmpty()) ? null : l.getHireDate());
    }

    @Override
    public void update(Lecturer l) {
        jdbcTemplate.update(
                "UPDATE lecturers SET first_name=?, last_name=?, email=?, phone=?, department_id=?, specialization=?, hire_date=? WHERE id=?",
                l.getFirstName(), l.getLastName(), l.getEmail(), l.getPhone(),
                l.getDepartmentId() == 0 ? null : l.getDepartmentId(),
                l.getSpecialization(),
                (l.getHireDate() == null || l.getHireDate().isEmpty()) ? null : l.getHireDate(),
                l.getId());
    }

    @Override
    public void delete(int id) {
        jdbcTemplate.update("DELETE FROM lecturers WHERE id=?", id);
    }

    @Override
    public int count() {
        Integer c = jdbcTemplate.queryForObject("SELECT COUNT(*) FROM lecturers", Integer.class);
        return c != null ? c : 0;
    }
}
