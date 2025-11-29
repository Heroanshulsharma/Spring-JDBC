package org.springjdbc.dao;

import org.springjdbc.entities.Student;

import java.util.List;

public interface StudentDao {

    public Integer saveStudent(Student student);

    public  Integer updateStudent(Student student);

    public Integer deleteStudent(List<Integer> ids);

    public Student getStudent(Integer id);

    public List<Student> getAllStudents();
}
