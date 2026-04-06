package com.course.c202301020409.service.impl;

import com.course.c202301020409.mapper.OrderMapper;
import com.course.c202301020409.model.Order;
import com.course.c202301020409.service.OrderService;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.Date;
import java.util.List;

@Service
public class OrderServiceImpl implements OrderService {

    @Autowired
    private OrderMapper orderMapper;

    @Override
    public PageInfo<Order> listOrders(int pageNum, int pageSize) {
        PageHelper.startPage(pageNum, pageSize);
        List<Order> orders = orderMapper.listOrders();
        return new PageInfo<>(orders);
    }

    @Override
    public Order getOrderById(Integer id) {
        if (id == null) {
            return null;
        }
        return orderMapper.getOrderByIdWithRelations(id);
    }

    @Override
    public boolean createOrder(Order order) {
        if (order == null) {
            return false;
        }
        Date now = new Date();
        order.setCreated_at(now);
        order.setUpdated_at(now);
        
        // 如果订单号为空，可以生成一个（这里简化处理，实际应该生成唯一订单号）
        if (order.getOrder_number() == null || order.getOrder_number().trim().isEmpty()) {
            order.setOrder_number("ORD" + System.currentTimeMillis());
        }
        
        return orderMapper.insertOrder(order) > 0;
    }

    @Override
    public boolean updateOrder(Order order) {
        if (order == null || order.getId() == null) {
            return false;
        }
        order.setUpdated_at(new Date());
        return orderMapper.updateOrder(order) > 0;
    }

    @Override
    public boolean deleteOrder(Integer id) {
        if (id == null) {
            return false;
        }
        return orderMapper.deleteOrderById(id) > 0;
    }

    @Override
    public List<Order> searchOrders(String keyword) {
        if (!StringUtils.hasText(keyword)) {
            return orderMapper.listOrders();
        }
        return orderMapper.searchOrdersWithRelations(keyword.trim());
    }

    @Override
    public List<Order> getOrdersByStudentId(Integer studentId) {
        if (studentId == null) {
            return null;
        }
        return orderMapper.getOrdersByStudentId(studentId);
    }

    @Override
    public List<Order> getOrdersByTeacherId(Integer teacherId) {
        if (teacherId == null) {
            return null;
        }
        return orderMapper.getOrdersByTeacherId(teacherId);
    }
}

