package com.university.dao.impl;

import com.university.dao.CourseDAO;
import com.university.model.Course;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class CourseDAOImpl implements CourseDAO {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    private final RowMapper<Course> rowMapper = (rs, rowNum) -> {
        Course c = new Course();
        c.setId(rs.getInt("id"));
        c.setName(rs.getString("name"));
        c.setCode(rs.getString("code"));
        c.setCredits(rs.getInt("credits"));
        c.setDepartmentId(rs.getInt("department_id"));
        c.setDepartmentName(rs.getString("dept_name"));
        c.setLecturerId(rs.getInt("lecturer_id"));
        c.setLecturerName(rs.getString("lecturer_name"));
        c.setDescription(rs.getString("description"));
        return c;
    };

    private static final String SELECT_WITH_JOINS = "SELECT c.*, d.name AS dept_name, " +
            "CONCAT(l.first_name, ' ', l.last_name) AS lecturer_name " +
            "FROM courses c " +
            "LEFT JOIN departments d ON c.department_id = d.id " +
            "LEFT JOIN lecturers l ON c.lecturer_id = l.id ";

    @Override
    public List<Course> findAll() {
        return jdbcTemplate.query(SELECT_WITH_JOINS + "ORDER BY c.code", rowMapper);
    }

    @Override
    public Course findById(int id) {
        List<Course> r = jdbcTemplate.query(
                SELECT_WITH_JOINS + "WHERE c.id=?", rowMapper, id);
        return r.isEmpty() ? null : r.get(0);
    }

    @Override
    public void save(Course c) {
        jdbcTemplate.update(
                "INSERT INTO courses (name, code, credits, department_id, lecturer_id, description) VALUES (?,?,?,?,?,?)",
                c.getName(), c.getCode(), c.getCredits(),
                c.getDepartmentId() == 0 ? null : c.getDepartmentId(),
                c.getLecturerId() == 0 ? null : c.getLecturerId(),
                c.getDescription());
    }

    @Override
    public void update(Course c) {
        jdbcTemplate.update(
                "UPDATE courses SET name=?, code=?, credits=?, department_id=?, lecturer_id=?, description=? WHERE id=?",
                c.getName(), c.getCode(), c.getCredits(),
                c.getDepartmentId() == 0 ? null : c.getDepartmentId(),
                c.getLecturerId() == 0 ? null : c.getLecturerId(),
                c.getDescription(), c.getId());
    }

    @Override
    public void delete(int id) {
        jdbcTemplate.update("DELETE FROM courses WHERE id=?", id);
    }

    @Override
    public int count() {
        Integer c = jdbcTemplate.queryForObject("SELECT COUNT(*) FROM courses", Integer.class);
        return c != null ? c : 0;
    }
}
