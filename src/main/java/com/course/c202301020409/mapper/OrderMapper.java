package com.course.c202301020409.mapper;

import com.course.c202301020409.model.Order;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface OrderMapper {
    // 分页查询订单列表（包含学生和教师信息）
    List<Order> listOrders();

    // 根据ID查询订单（包含学生和教师信息）
    Order getOrderByIdWithRelations(@Param("id") Integer id);

    // 新增订单
    int insertOrder(Order order);

    // 更新订单信息
    int updateOrder(Order order);

    // 根据ID删除订单
    int deleteOrderById(@Param("id") Integer id);

    // 模糊搜索订单（包含学生和教师信息）
    List<Order> searchOrdersWithRelations(@Param("keyword") String keyword);

    // 根据学生ID查询订单列表
    List<Order> getOrdersByStudentId(@Param("studentId") Integer studentId);

    // 根据教师ID查询订单列表
    List<Order> getOrdersByTeacherId(@Param("teacherId") Integer teacherId);
}

