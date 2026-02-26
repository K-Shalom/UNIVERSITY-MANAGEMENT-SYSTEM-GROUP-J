package com.university.dao.impl;

import com.university.dao.StudentDAO;
import com.university.model.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class StudentDAOImpl implements StudentDAO {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    private final RowMapper<Student> rowMapper = (rs, rowNum) -> {
        Student s = new Student();
        s.setId(rs.getInt("id"));
        s.setStudentId(rs.getString("student_id"));
        s.setFirstName(rs.getString("first_name"));
        s.setLastName(rs.getString("last_name"));
        s.setEmail(rs.getString("email"));
        s.setPhone(rs.getString("phone"));
        s.setDepartmentId(rs.getInt("department_id"));
        s.setDepartmentName(rs.getString("dept_name"));
        s.setYearOfStudy(rs.getInt("year_of_study"));
        Object ed = rs.getObject("enrollment_date");
        s.setEnrollmentDate(ed != null ? ed.toString() : "");
        return s;
    };

    private static final String SELECT_WITH_DEPT = "SELECT s.*, d.name AS dept_name FROM students s " +
            "LEFT JOIN departments d ON s.department_id = d.id ";

    @Override
    public List<Student> findAll() {
        return jdbcTemplate.query(SELECT_WITH_DEPT + "ORDER BY s.student_id", rowMapper);
    }

    @Override
    public Student findById(int id) {
        List<Student> r = jdbcTemplate.query(
                SELECT_WITH_DEPT + "WHERE s.id=?", rowMapper, id);
        return r.isEmpty() ? null : r.get(0);
    }

    @Override
    public void save(Student s) {
        jdbcTemplate.update(
                "INSERT INTO students (student_id, first_name, last_name, email, phone, department_id, year_of_study, enrollment_date) VALUES (?,?,?,?,?,?,?,?)",
                s.getStudentId(), s.getFirstName(), s.getLastName(), s.getEmail(), s.getPhone(),
                s.getDepartmentId() == 0 ? null : s.getDepartmentId(),
                s.getYearOfStudy(),
                (s.getEnrollmentDate() == null || s.getEnrollmentDate().isEmpty()) ? null : s.getEnrollmentDate());
    }

    @Override
    public void update(Student s) {
        jdbcTemplate.update(
                "UPDATE students SET student_id=?, first_name=?, last_name=?, email=?, phone=?, department_id=?, year_of_study=?, enrollment_date=? WHERE id=?",
                s.getStudentId(), s.getFirstName(), s.getLastName(), s.getEmail(), s.getPhone(),
                s.getDepartmentId() == 0 ? null : s.getDepartmentId(),
                s.getYearOfStudy(),
                (s.getEnrollmentDate() == null || s.getEnrollmentDate().isEmpty()) ? null : s.getEnrollmentDate(),
                s.getId());
    }

    @Override
    public void delete(int id) {
        jdbcTemplate.update("DELETE FROM students WHERE id=?", id);
    }

    @Override
    public int count() {
        Integer c = jdbcTemplate.queryForObject("SELECT COUNT(*) FROM students", Integer.class);
        return c != null ? c : 0;
    }
}
