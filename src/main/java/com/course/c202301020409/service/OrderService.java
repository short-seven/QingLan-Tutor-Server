package com.course.c202301020409.service;

import com.course.c202301020409.model.Order;
import com.github.pagehelper.PageInfo;

import java.util.List;

public interface OrderService {
    // 分页查询订单列表（包含学生和教师信息）
    PageInfo<Order> listOrders(int pageNum, int pageSize);

    // 根据ID查询订单（包含学生和教师信息）
    Order getOrderById(Integer id);

    // 新增订单
    boolean createOrder(Order order);

    // 更新订单信息
    boolean updateOrder(Order order);

    // 删除订单
    boolean deleteOrder(Integer id);

    // 模糊搜索订单（包含学生和教师信息）
    List<Order> searchOrders(String keyword);

    // 根据学生ID查询订单列表
    List<Order> getOrdersByStudentId(Integer studentId);

    // 根据教师ID查询订单列表
    List<Order> getOrdersByTeacherId(Integer teacherId);
}

