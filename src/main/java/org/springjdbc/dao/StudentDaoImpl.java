package org.springjdbc.dao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;
import org.springjdbc.entities.Student;

import java.util.Collections;
import java.util.List;

@Component("studentDao")
public class StudentDaoImpl implements StudentDao{


    @Autowired
    private JdbcTemplate jdbcTemplate;

    public JdbcTemplate jdbcTemplate() {
        return jdbcTemplate;
    }

    public void setJdbcTemplate(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public Integer saveStudent(Student student) {
        String query = "insert into student (id, name, address) values (?,?,?)";
        return jdbcTemplate.update(query, student.id(), student.name(), student.address());
    }

    @Override
    public Integer updateStudent(Student student) {
        String query = "update student set name = ?, address = ? where id = ?";
        return  jdbcTemplate.update(query,student.name(), student.address(), student.id());
    }

    @Override
    public Integer deleteStudent(List<Integer> ids) {
        String placeholders = String.join(",", Collections.nCopies(ids.size(), "?"));
        String query = "delete from student where id in (" + placeholders + ")";
       return jdbcTemplate.update(query,ids.toArray());
    }

    @Override
    public Student getStudent(Integer id) {
        String query = "select * from student where id = ?";

        return  jdbcTemplate.queryForObject(query,(rs,rowNum)->
            new Student(rs.getInt(1), rs.getString(2), rs.getString(3)),id);
//        return  jdbcTemplate.queryForObject(query, new RowMapper<Student>() {
//            @Override
//            public Student mapRow(ResultSet rs, int rowNum) throws SQLException {
//                Student student = new Student(rs.getInt(1), rs.getString(2), rs.getString(3));
//                return student;
//            }
//        }, id);
    }

    @Override
    public List<Student> getAllStudents() {
        String query = "select * from student";
        return  jdbcTemplate.query(query,(rs,rowNum)->
                new Student(rs.getInt(1), rs.getString(2), rs.getString(3)));
    }
}
