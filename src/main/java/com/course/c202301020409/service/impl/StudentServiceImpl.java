package com.course.c202301020409.service.impl;

import com.course.c202301020409.mapper.StudentMapper;
import com.course.c202301020409.model.Student;
import com.course.c202301020409.service.StudentService;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.Date;
import java.util.List;

@Service
public class StudentServiceImpl implements StudentService {

    @Autowired
    private StudentMapper studentMapper;

    @Override
    public PageInfo<Student> listStudents(int pageNum, int pageSize) {
        PageHelper.startPage(pageNum, pageSize);
        List<Student> students = studentMapper.listStudents();
        return new PageInfo<>(students);
    }

    @Override
    public Student getStudentById(Integer id) {
        if (id == null) {
            return null;
        }
        return studentMapper.getStudentById(id);
    }

    @Override
    public boolean createStudent(Student student) {
        if (student == null) {
            return false;
        }
        Date now = new Date();
        student.setCreated_at(now);
        student.setUpdated_at(now);
        return studentMapper.insertStudent(student) > 0;
    }

    @Override
    public boolean updateStudent(Student student) {
        if (student == null || student.getId() == null) {
            return false;
        }
        student.setUpdated_at(new Date());
        return studentMapper.updateStudent(student) > 0;
    }

    @Override
    public boolean deleteStudent(Integer id) {
        if (id == null) {
            return false;
        }
        return studentMapper.deleteStudentById(id) > 0;
    }

    @Override
    public List<Student> searchStudents(String keyword) {
        if (!StringUtils.hasText(keyword)) {
            return studentMapper.listStudents();
        }
        return studentMapper.searchStudents(keyword.trim());
    }
}

