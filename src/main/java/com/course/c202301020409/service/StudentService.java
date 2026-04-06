package com.course.c202301020409.service;

import com.course.c202301020409.model.Student;
import com.github.pagehelper.PageInfo;

import java.util.List;

public interface StudentService {
    PageInfo<Student> listStudents(int pageNum, int pageSize);

    Student getStudentById(Integer id);

    boolean createStudent(Student student);

    boolean updateStudent(Student student);

    boolean deleteStudent(Integer id);

    List<Student> searchStudents(String keyword);
}

