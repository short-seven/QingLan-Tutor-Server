package com.course.c202301020409.service;

import com.course.c202301020409.model.Teacher;
import com.github.pagehelper.PageInfo;

import java.util.List;

public interface TeacherService {
    // 原有方法：获取所有教师及其关联数据
    List<Teacher> getAllTeacherWithTeacherAvailableSlotAndReview();

    // 分页查询教师列表（包含关联数据）
    PageInfo<Teacher> listTeachers(int pageNum, int pageSize);

    // 根据ID查询教师（包含关联数据）
    Teacher getTeacherById(Integer id);

    // 新增教师（包含关联数据）
    boolean createTeacher(Teacher teacher);

    // 更新教师信息（包含关联数据）
    boolean updateTeacher(Teacher teacher);

    // 删除教师（级联删除关联数据）
    boolean deleteTeacher(Integer id);

    // 模糊搜索教师（包含关联表字段）
    List<Teacher> searchTeachers(String keyword);
}


