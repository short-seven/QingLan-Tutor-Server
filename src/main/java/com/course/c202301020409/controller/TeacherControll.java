package com.course.c202301020409.controller;

import com.course.c202301020409.model.Teacher;
import com.course.c202301020409.service.TeacherService;
import com.course.c202301020409.utlls.Result;
import com.github.pagehelper.PageInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin
@RestController
@RequestMapping("/teacher")
public class TeacherControll {
    @Autowired
    private TeacherService teacherService;

    /**
     * 获取教师及其可用时间和评价（原有接口）
     */
    @RequestMapping("teacherwithtimeandreview")
    public Result teacherwithtimeandreview() {
        List<Teacher> result = teacherService.getAllTeacherWithTeacherAvailableSlotAndReview();
        return Result.ok().put("data", result);
    }

    /**
     * 分页查询教师列表（包含关联数据）
     */
    @GetMapping("/list")
    public Result listTeachers(@RequestParam(defaultValue = "1") int pageNum,
                               @RequestParam(defaultValue = "10") int pageSize) {
        PageInfo<Teacher> pageInfo = teacherService.listTeachers(pageNum, pageSize);
        return Result.ok().put("data", pageInfo);
    }

    /**
     * 根据主键查询教师详情（包含关联数据）
     */
    @GetMapping("/{id}")
    public Result getTeacherById(@PathVariable Integer id) {
        Teacher teacher = teacherService.getTeacherById(id);
        if (teacher == null) {
            return Result.error("教师不存在");
        }
        return Result.ok().put("data", teacher);
    }

    /**
     * 新增教师（包含关联数据）
     * 请求体应包含 Teacher 对象，以及 teacherAvailableSlotsList 和 reviewsList
     */
    @PostMapping
    public Result createTeacher(@RequestBody Teacher teacher) {
        boolean success = teacherService.createTeacher(teacher);
        return success ? Result.ok("新增教师成功").put("id", teacher.getId()) : Result.error("新增教师失败");
    }

    /**
     * 更新教师信息（包含关联数据）
     * 注意：更新时会先删除旧的关联数据，再插入新的关联数据
     */
    @PutMapping("/{id}")
    public Result updateTeacher(@PathVariable Integer id, @RequestBody Teacher teacher) {
        teacher.setId(id);
        boolean success = teacherService.updateTeacher(teacher);
        return success ? Result.ok("更新教师成功") : Result.error("更新教师失败");
    }

    /**
     * 删除教师（级联删除关联数据）
     */
    @DeleteMapping("/{id}")
    public Result deleteTeacher(@PathVariable Integer id) {
        boolean success = teacherService.deleteTeacher(id);
        return success ? Result.ok("删除教师成功") : Result.error("删除教师失败");
    }

    /**
     * 模糊搜索教师（包含关联表字段）
     * 支持搜索：姓名、大学、专业、联系方式、微信ID、教学风格、评价内容
     */
    @GetMapping("/search")
    public Result searchTeachers(@RequestParam(required = false) String keyword) {
        List<Teacher> teachers = teacherService.searchTeachers(keyword);
        return Result.ok().put("data", teachers);
    }
}
