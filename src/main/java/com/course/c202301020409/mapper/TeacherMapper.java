package com.course.c202301020409.mapper;

import com.course.c202301020409.model.Review;
import com.course.c202301020409.model.Teacher;
import com.course.c202301020409.model.TeacherAvailableSlot;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface TeacherMapper {
    // 原有方法：获取所有教师及其关联数据
    List<Teacher> getAllTeacherWithTeacherAvailableSlotAndReview();

    // 分页查询教师列表（包含关联数据）
    List<Teacher> listTeachersWithRelations();

    // 根据ID查询教师（包含关联数据）
    Teacher getTeacherByIdWithRelations(@Param("id") Integer id);

    // 新增教师主表
    int insertTeacher(Teacher teacher);

    // 新增教师可用时间段
    int insertTeacherAvailableSlot(TeacherAvailableSlot slot);

    // 新增评价
    int insertReview(Review review);

    // 更新教师主表
    int updateTeacher(Teacher teacher);

    // 删除教师的所有可用时间段
    int deleteTeacherAvailableSlotsByTeacherId(@Param("teacherId") Integer teacherId);

    // 删除教师的所有评价
    int deleteReviewsByTeacherId(@Param("teacherId") Integer teacherId);

    // 删除教师主表
    int deleteTeacherById(@Param("id") Integer id);

    // 模糊搜索教师（包含关联表字段）
    List<Teacher> searchTeachersWithRelations(@Param("keyword") String keyword);
}


