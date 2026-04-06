package com.course.c202301020409.controller;

import com.course.c202301020409.model.Student;
import com.course.c202301020409.service.StudentService;
import com.course.c202301020409.utlls.Result;
import com.github.pagehelper.PageInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin
@RestController
@RequestMapping("/student")
public class StudentController {

    @Autowired
    private StudentService studentService;

    /**
     * 分页查询学生列表
     */
    @GetMapping("/list")
    public Result listStudents(@RequestParam(defaultValue = "1") int pageNum,
                               @RequestParam(defaultValue = "10") int pageSize) {
        PageInfo<Student> pageInfo = studentService.listStudents(pageNum, pageSize);
        return Result.ok().put("data", pageInfo);
    }

    /**
     * 根据主键查询学生详情
     */
    @GetMapping("/{id}")
    public Result getStudentById(@PathVariable Integer id) {
        Student student = studentService.getStudentById(id);
        if (student == null) {
            return Result.error("学生不存在");
        }
        return Result.ok().put("data", student);
    }

    /**
     * 新增学生
     */
    @PostMapping
    public Result createStudent(@RequestBody Student student) {
        boolean success = studentService.createStudent(student);
        return success ? Result.ok("新增学生成功").put("id", student.getId()) : Result.error("新增学生失败");
    }

    /**
     * 更新学生信息
     */
    @PutMapping("/{id}")
    public Result updateStudent(@PathVariable Integer id, @RequestBody Student student) {
        student.setId(id);
        boolean success = studentService.updateStudent(student);
        return success ? Result.ok("更新学生成功") : Result.error("更新学生失败");
    }

    /**
     * 删除学生
     */
    @DeleteMapping("/{id}")
    public Result deleteStudent(@PathVariable Integer id) {
        boolean success = studentService.deleteStudent(id);
        return success ? Result.ok("删除学生成功") : Result.error("删除学生失败");
    }

    /**
     * 模糊搜索（按姓名 / 学校 / 联系方式）
     */
    @GetMapping("/search")
    public Result searchStudents(@RequestParam(required = false) String keyword) {
        List<Student> students = studentService.searchStudents(keyword);
        return Result.ok().put("data", students);
    }
}

