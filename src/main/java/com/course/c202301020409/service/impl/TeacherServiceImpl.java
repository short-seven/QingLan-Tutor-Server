package com.course.c202301020409.service.impl;

import com.course.c202301020409.mapper.TeacherMapper;
import com.course.c202301020409.model.Review;
import com.course.c202301020409.model.Teacher;
import com.course.c202301020409.model.TeacherAvailableSlot;
import com.course.c202301020409.service.TeacherService;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

@Service
public class TeacherServiceImpl implements TeacherService {
    @Autowired
    TeacherMapper teacherMapper;

    @Override
    public List<Teacher> getAllTeacherWithTeacherAvailableSlotAndReview() {
        return teacherMapper.getAllTeacherWithTeacherAvailableSlotAndReview();
    }

    @Override
    public PageInfo<Teacher> listTeachers(int pageNum, int pageSize) {
        PageHelper.startPage(pageNum, pageSize);
        List<Teacher> teachers = teacherMapper.listTeachersWithRelations();
        return new PageInfo<>(teachers);
    }

    @Override
    public Teacher getTeacherById(Integer id) {
        if (id == null) {
            return null;
        }
        return teacherMapper.getTeacherByIdWithRelations(id);
    }

    @Override
    @Transactional
    public boolean createTeacher(Teacher teacher) {
        if (teacher == null) {
            return false;
        }
        Date now = new Date();
        teacher.setCreated_at(now);
        teacher.setUpdated_at(now);

        teacher.setStatus(null);

        if (teacher.getTotal_orders() == null) {
            teacher.setTotal_orders(0);
        }
        if (teacher.getAvg_rating() == null) {
            teacher.setAvg_rating(BigDecimal.ZERO);
        }

        int result = teacherMapper.insertTeacher(teacher);
        if (result <= 0) {
            return false;
        }

        if (teacher.getTeacherAvailableSlotsList() != null && !teacher.getTeacherAvailableSlotsList().isEmpty()) {
            for (TeacherAvailableSlot slot : teacher.getTeacherAvailableSlotsList()) {
                slot.setTeacher_id(teacher.getId());
                if (slot.getCreated_at() == null) {
                    slot.setCreated_at(now);
                }
                teacherMapper.insertTeacherAvailableSlot(slot);
            }
        }

        if (teacher.getReviewsList() != null && !teacher.getReviewsList().isEmpty()) {
            for (Review review : teacher.getReviewsList()) {
                review.setTeacher_id(teacher.getId());
                if (review.getCreated_at() == null) {
                    review.setCreated_at(now);
                }
                teacherMapper.insertReview(review);
            }
        }

        return true;
    }

    @Override
    @Transactional
    public boolean updateTeacher(Teacher teacher) {
        if (teacher == null || teacher.getId() == null) {
            return false;
        }

        teacher.setUpdated_at(new Date());

        int result = teacherMapper.updateTeacher(teacher);
        if (result <= 0) {
            return false;
        }

        teacherMapper.deleteTeacherAvailableSlotsByTeacherId(teacher.getId());
        teacherMapper.deleteReviewsByTeacherId(teacher.getId());

        Date now = new Date();
        if (teacher.getTeacherAvailableSlotsList() != null && !teacher.getTeacherAvailableSlotsList().isEmpty()) {
            for (TeacherAvailableSlot slot : teacher.getTeacherAvailableSlotsList()) {
                slot.setTeacher_id(teacher.getId());
                if (slot.getCreated_at() == null) {
                    slot.setCreated_at(now);
                }
                teacherMapper.insertTeacherAvailableSlot(slot);
            }
        }

        if (teacher.getReviewsList() != null && !teacher.getReviewsList().isEmpty()) {
            for (Review review : teacher.getReviewsList()) {
                review.setTeacher_id(teacher.getId());
                if (review.getCreated_at() == null) {
                    review.setCreated_at(now);
                }
                teacherMapper.insertReview(review);
            }
        }

        return true;
    }

    @Override
    @Transactional
    public boolean deleteTeacher(Integer id) {
        if (id == null) {
            return false;
        }

        teacherMapper.deleteTeacherAvailableSlotsByTeacherId(id);
        teacherMapper.deleteReviewsByTeacherId(id);

        return teacherMapper.deleteTeacherById(id) > 0;
    }

    @Override
    public List<Teacher> searchTeachers(String keyword) {
        if (!StringUtils.hasText(keyword)) {
            return teacherMapper.listTeachersWithRelations();
        }
        return teacherMapper.searchTeachersWithRelations(keyword.trim());
    }
}


