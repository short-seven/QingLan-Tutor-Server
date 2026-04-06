package com.course.c202301020409.mapper;

import com.course.c202301020409.model.Student;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface StudentMapper {
    List<Student> listStudents();

    Student getStudentById(@Param("id") Integer id);

    int insertStudent(Student student);

    int updateStudent(Student student);

    int deleteStudentById(@Param("id") Integer id);

    List<Student> searchStudents(@Param("keyword") String keyword);
}

