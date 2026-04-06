package com.course.c202301020409.controller;

import com.course.c202301020409.model.Order;
import com.course.c202301020409.service.OrderService;
import com.course.c202301020409.utlls.Result;
import com.github.pagehelper.PageInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin
@RestController
@RequestMapping("/order")
public class OrderController {

    @Autowired
    private OrderService orderService;

    /**
     * 分页查询订单列表（包含学生和教师信息）
     */
    @GetMapping("/list")
    public Result listOrders(@RequestParam(defaultValue = "1") int pageNum,
                             @RequestParam(defaultValue = "10") int pageSize) {
        PageInfo<Order> pageInfo = orderService.listOrders(pageNum, pageSize);
        return Result.ok().put("data", pageInfo);
    }

    /**
     * 根据主键查询订单详情（包含学生和教师信息）
     */
    @GetMapping("/{id}")
    public Result getOrderById(@PathVariable Integer id) {
        Order order = orderService.getOrderById(id);
        if (order == null) {
            return Result.error("订单不存在");
        }
        return Result.ok().put("data", order);
    }

    /**
     * 新增订单
     */
    @PostMapping
    public Result createOrder(@RequestBody Order order) {
        boolean success = orderService.createOrder(order);
        return success ? Result.ok("新增订单成功").put("id", order.getId()) : Result.error("新增订单失败");
    }

    /**
     * 更新订单信息
     */
    @PutMapping("/{id}")
    public Result updateOrder(@PathVariable Integer id, @RequestBody Order order) {
        order.setId(id);
        boolean success = orderService.updateOrder(order);
        return success ? Result.ok("更新订单成功") : Result.error("更新订单失败");
    }

    /**
     * 删除订单
     */
    @DeleteMapping("/{id}")
    public Result deleteOrder(@PathVariable Integer id) {
        boolean success = orderService.deleteOrder(id);
        return success ? Result.ok("删除订单成功") : Result.error("删除订单失败");
    }

    /**
     * 模糊搜索订单（包含学生和教师信息）
     * 支持搜索：订单号、学生姓名、教师姓名、订单状态、教学模式、教学地址
     */
    @GetMapping("/search")
    public Result searchOrders(@RequestParam(required = false) String keyword) {
        List<Order> orders = orderService.searchOrders(keyword);
        return Result.ok().put("data", orders);
    }

    /**
     * 根据学生ID查询订单列表
     */
    @GetMapping("/student/{studentId}")
    public Result getOrdersByStudentId(@PathVariable Integer studentId) {
        List<Order> orders = orderService.getOrdersByStudentId(studentId);
        return Result.ok().put("data", orders);
    }

    /**
     * 根据教师ID查询订单列表
     */
    @GetMapping("/teacher/{teacherId}")
    public Result getOrdersByTeacherId(@PathVariable Integer teacherId) {
        List<Order> orders = orderService.getOrdersByTeacherId(teacherId);
        return Result.ok().put("data", orders);
    }
}

