# 后端API接口文档

## 1. 项目概述

本项目是一个基于Spring Boot的后端服务，提供了用户管理、订单管理、帖子管理和学生管理等功能模块。所有接口均支持跨域访问，采用RESTful风格设计。

## 2. 通用响应格式

所有接口均返回统一的JSON格式响应：

```json
{
  "code": 0, // 0表示成功，非0表示失败
  "msg": "成功", // 响应消息
  "data": {} // 响应数据（可选）
}
```

## 3. 接口详情

### 3.1 用户管理接口（/user）

#### 用户注册

- **URL**: `/user/adduser`
- **请求方法**: POST
- **功能描述**: 用户注册
- **请求参数**:
  | 参数名 | 类型 | 必填 | 描述 |
  | --- | --- | --- | --- |
  | username | string | 是 | 用户名 |
  | password | string | 是 | 密码 |
  | email | string | 是 | 邮箱 |
  | phone | string | 否 | 手机号 |
  | realname | string | 否 | 真实姓名 |
  | avatar | string | 否 | 头像URL |
- **响应示例**:
  ```json
  {
    "code": 0,
    "msg": "添加成功"
  }
  ```

#### 用户登录

- **URL**: `/user/logincommit1`
- **请求方法**: POST
- **功能描述**: 用户登录
- **请求参数**:
  | 参数名 | 类型 | 必填 | 描述 |
  | --- | --- | --- | --- |
  | username | string | 是 | 用户名 |
  | password | string | 是 | 密码 |
- **响应示例**:
  ```json
  {
    "code": 0,
    "msg": "登录成功",
    "data": {
      "id": 1,
      "username": "user1",
      "email": "user1@example.com"
    }
  }
  ```

#### 获取用户信息

- **URL**: `/user/getuserinfo`
- **请求方法**: GET
- **功能描述**: 根据用户名获取用户信息
- **请求参数**:
  | 参数名 | 类型 | 必填 | 描述 |
  | --- | --- | --- | --- |
  | username | string | 是 | 用户名 |
- **响应示例**:
  ```json
  {
    "code": 0,
    "msg": "获取用户详情成功",
    "data": {
      "id": 1,
      "username": "user1",
      "email": "user1@example.com"
    }
  }
  ```

### 教师管理接口（/teacher）

#### 获取教师及其可用时间和评价

- **URL**: `/teacher/teacherwithtimeandreview`
- **请求方法**: GET
- **功能描述**: 获取所有教师信息，包括他们的可用时间和评价
- **请求参数**: 无
- **响应示例**:
  ```json
  {
    "code": 0,
    "msg": "成功",
    "data": [
      {
        "id": 1,
        "real_name": "张老师",
        "university": "某大学",
        "teacherAvailableSlotsList": [
          {
            "id": 1,
            "day_of_week": "周一",
            "start_time": "09:00",
            "end_time": "11:00"
          }
        ],
        "reviewsList": [
          {
            "id": 1,
            "content": "教学认真负责",
            "rating": 5
          }
        ]
      }
    ]
  }
  ```

#### 分页查询教师列表

- **URL**: `/teacher/list`
- **请求方法**: GET
- **功能描述**: 分页查询教师列表，包含关联数据
- **请求参数**:
  | 参数名 | 类型 | 必填 | 默认值 | 描述 |
  | --- | --- | --- | --- | --- |
  | pageNum | int | 否 | 1 | 当前页码 |
  | pageSize | int | 否 | 10 | 每页大小 |
- **响应示例**:
  ```json
  {
    "code": 0,
    "msg": "成功",
    "data": {
      "pageNum": 1,
      "pageSize": 10,
      "total": 50,
      "list": [
        {
          "id": 1,
          "real_name": "张老师",
          "university": "某大学"
        }
      ]
    }
  }
  ```

#### 根据主键查询教师详情

- **URL**: `/teacher/{id}`
- **请求方法**: GET
- **功能描述**: 根据ID查询教师详情，包含关联数据
- **请求参数**:
  | 参数名 | 类型 | 必填 | 描述 |
  | --- | --- | --- | --- |
  | id | int | 是 | 教师ID |
- **响应示例**:
  ```json
  {
    "code": 0,
    "msg": "成功",
    "data": {
      "id": 1,
      "real_name": "张老师",
      "university": "某大学",
      "teacherAvailableSlotsList": [],
      "reviewsList": []
    }
  }
  ```

#### 新增教师

- **URL**: `/teacher`
- **请求方法**: POST
- **功能描述**: 新增教师，包含关联数据
- **请求参数**: 同前（Teacher 对象及关联集合）
- **响应示例**:
  ```json
  {
    "code": 0,
    "msg": "新增教师成功",
    "data": {
      "id": 1
    }
  }
  ```

#### 更新教师信息

- **URL**: `/teacher/{id}`
- **请求方法**: PUT
- **功能描述**: 更新教师信息，包含关联数据
- **请求参数**: 同前
- **响应示例**:
  ```json
  {
    "code": 0,
    "msg": "更新教师成功"
  }
  ```

#### 删除教师

- **URL**: `/teacher/{id}`
- **请求方法**: DELETE
- **功能描述**: 删除教师，级联删除关联数据
- **请求参数**: id
- **响应示例**:
  ```json
  {
    "code": 0,
    "msg": "删除教师成功"
  }
  ```

#### 模糊搜索教师

- **URL**: `/teacher/search`
- **请求方法**: GET
- **功能描述**: 模糊搜索教师，支持姓名、大学、专业、联系方式、微信ID、教学风格、评价内容
- **请求参数**:
  | 参数名 | 类型 | 必填 | 描述 |
  | --- | --- | --- | --- |
  | keyword | string | 否 | 搜索关键词 |
- **响应示例**:
  ```json
  {
    "code": 0,
    "msg": "成功",
    "data": [
      {
        "id": 1,
        "real_name": "张老师",
        "university": "某大学"
      }
    ]
  }
  ```

### 3.2 订单管理接口（/order）

#### 3.2.1 分页查询订单列表

- **URL**: `/order/list`
- **请求方法**: GET
- **功能描述**: 分页查询订单列表，包含学生和教师信息
- **请求参数**:
  | 参数名 | 类型 | 必填 | 默认值 | 描述 |
  | --- | --- | --- | --- | --- |
  | pageNum | int | 否 | 1 | 当前页码 |
  | pageSize | int | 否 | 10 | 每页大小 |
- **响应示例**:
  ```json
  {
    "code": 0,
    "msg": "成功",
    "data": {
      "pageNum": 1,
      "pageSize": 10,
      "total": 20,
      "list": [
        {
          "id": 1,
          "orderNo": "ORD202301010001",
          "student": {
            "id": 1,
            "name": "小明"
          },
          "teacher": {
            "id": 1,
            "name": "张老师"
          },
          "status": "已完成"
        }
      ]
    }
  }
  ```

#### 3.2.2 根据主键查询订单详情

- **URL**: `/order/{id}`
- **请求方法**: GET
- **功能描述**: 根据ID查询订单详情，包含学生和教师信息
- **请求参数**:
  | 参数名 | 类型 | 必填 | 描述 |
  | --- | --- | --- | --- |
  | id | int | 是 | 订单ID |
- **响应示例**:
  ```json
  {
    "code": 0,
    "msg": "成功",
    "data": {
      "id": 1,
      "orderNo": "ORD202301010001",
      "student": {
        "id": 1,
        "name": "小明"
      },
      "teacher": {
        "id": 1,
        "name": "张老师"
      },
      "status": "已完成",
      "createTime": "2023-01-01 10:00:00"
    }
  }
  ```

#### 3.2.3 新增订单

- **URL**: `/order`
- **请求方法**: POST
- **功能描述**: 新增订单
- **请求参数**:
  ```json
  {
    "orderNo": "ORD202301010001",
    "studentId": 1,
    "teacherId": 1,
    "status": "待支付",
    "amount": 200
  }
  ```
- **响应示例**:
  ```json
  {
    "code": 0,
    "msg": "新增订单成功",
    "data": {
      "id": 1
    }
  }
  ```

#### 3.2.4 更新订单信息

- **URL**: `/order/{id}`
- **请求方法**: PUT
- **功能描述**: 更新订单信息
- **请求参数**:
  | 参数名 | 类型 | 必填 | 描述 |
  | --- | --- | --- | --- |
  | id | int | 是 | 订单ID |
  | body | Order | 是 | 订单信息 |
- **响应示例**:
  ```json
  {
    "code": 0,
    "msg": "更新订单成功"
  }
  ```

#### 3.2.5 删除订单

- **URL**: `/order/{id}`
- **请求方法**: DELETE
- **功能描述**: 删除订单
- **请求参数**:
  | 参数名 | 类型 | 必填 | 描述 |
  | --- | --- | --- | --- |
  | id | int | 是 | 订单ID |
- **响应示例**:
  ```json
  {
    "code": 0,
    "msg": "删除订单成功"
  }
  ```

#### 3.2.6 模糊搜索订单

- **URL**: `/order/search`
- **请求方法**: GET
- **功能描述**: 模糊搜索订单，支持订单号、学生姓名、教师姓名、订单状态、教学模式、教学地址
- **请求参数**:
  | 参数名 | 类型 | 必填 | 描述 |
  | --- | --- | --- | --- |
  | keyword | string | 否 | 搜索关键词 |
- **响应示例**:
  ```json
  {
    "code": 0,
    "msg": "成功",
    "data": [
      {
        "id": 1,
        "orderNo": "ORD202301010001",
        "student": {
          "id": 1,
          "name": "小明"
        },
        "teacher": {
          "id": 1,
          "name": "张老师"
        },
        "status": "已完成"
      }
    ]
  }
  ```

#### 3.2.7 根据学生ID查询订单列表

- **URL**: `/order/student/{studentId}`
- **请求方法**: GET
- **功能描述**: 根据学生ID查询该学生的所有订单
- **请求参数**:
  | 参数名 | 类型 | 必填 | 描述 |
  | --- | --- | --- | --- |
  | studentId | int | 是 | 学生ID |
- **响应示例**:
  ```json
  {
    "code": 0,
    "msg": "成功",
    "data": [
      {
        "id": 1,
        "orderNo": "ORD202301010001",
        "status": "已完成"
      }
    ]
  }
  ```

#### 3.2.8 根据教师ID查询订单列表

- **URL**: `/order/teacher/{teacherId}`
- **请求方法**: GET
- **功能描述**: 根据教师ID查询该教师的所有订单
- **请求参数**:
  | 参数名 | 类型 | 必填 | 描述 |
  | --- | --- | --- | --- |
  | teacherId | int | 是 | 教师ID |
- **响应示例**:
  ```json
  {
    "code": 0,
    "msg": "成功",
    "data": [
      {
        "id": 1,
        "orderNo": "ORD202301010001",
        "status": "已完成"
      }
    ]
  }
  ```

### 3.3 帖子管理接口（/post）

#### 3.3.1 分页查询帖子列表

- **URL**: `/post/postlist`
- **请求方法**: GET
- **功能描述**: 分页查询帖子列表
- **请求参数**:
  | 参数名 | 类型 | 必填 | 描述 |
  | --- | --- | --- | --- |
  | pageNum | int | 是 | 当前页码 |
  | pageSize | int | 是 | 每页大小 |
- **响应示例**:
  ```json
  {
    "code": 0,
    "msg": "成功",
    "data": {
      "pageNum": 1,
      "pageSize": 10,
      "total": 30,
      "list": [
        {
          "post_id": 1,
          "title": "数学学习方法",
          "content": "分享一些数学学习技巧...",
          "questionPost": {
            "id": 1,
            "question": "如何提高数学成绩？"
          }
        }
      ]
    }
  }
  ```

#### 3.3.2 新增帖子

- **URL**: `/post/add`
- **请求方法**: POST
- **功能描述**: 新增帖子，包含主帖和关联的问答帖
- **请求参数**:
  ```json
  {
    "title": "数学学习方法",
    "content": "分享一些数学学习技巧...",
    "questionPost": {
      "question": "如何提高数学成绩？"
    }
  }
  ```
- **响应示例**:
  ```json
  {
    "code": 0,
    "msg": "帖子发布成功",
    "data": {
      "postId": 1
    }
  }
  ```

#### 3.3.3 删除帖子

- **URL**: `/post/delete/{id}`
- **请求方法**: DELETE
- **功能描述**: 删除帖子，同时删除关联的问答帖
- **请求参数**:
  | 参数名 | 类型 | 必填 | 描述 |
  | --- | --- | --- | --- |
  | id | int | 是 | 帖子ID |
- **响应示例**:
  ```json
  {
    "code": 0,
    "msg": "帖子及关联数据删除成功"
  }
  ```

#### 3.3.4 更新帖子

- **URL**: `/post/update`
- **请求方法**: PUT
- **功能描述**: 更新帖子信息，包括关联的问答帖
- **请求参数**:
  ```json
  {
    "post_id": 1,
    "title": "更新后的标题",
    "content": "更新后的内容...",
    "questionPost": {
      "id": 1,
      "question": "更新后的问题..."
    }
  }
  ```
- **响应示例**:
  ```json
  {
    "code": 0,
    "msg": "成功",
    "data": {
      "postId": 1
    }
  }
  ```

#### 3.3.5 根据标题搜索帖子

- **URL**: `/post/getpostbytitle`
- **请求方法**: GET
- **功能描述**: 根据标题搜索帖子
- **请求参数**:
  | 参数名 | 类型 | 必填 | 描述 |
  | --- | --- | --- | --- |
  | title | string | 是 | 帖子标题 |
- **响应示例**:
  ```json
  {
    "code": 0,
    "msg": "成功",
    "data": [
      {
        "post_id": 1,
        "title": "数学学习方法",
        "content": "分享一些数学学习技巧..."
      }
    ]
  }
  ```
#### 帖子点赞 / 取消点赞

- **URL**: `/post/{id}/like`
- **请求方法**: POST
- **功能描述**: 对指定帖子增加点赞数（like_count 自增）
- **请求参数**:
  | 参数名 | 类型 | 必填 | 描述 |
  | --- | --- | --- | --- |
  | id | int | 是 | 帖子ID |
- **响应示例**:
  ```json
  {
    "code": 0,
    "msg": "点赞成功"
  }
  ```

- **URL**: `/post/{id}/unlike`
- **请求方法**: POST
- **功能描述**: 对指定帖子取消点赞（like_count 自减，且不低于0）
- **请求参数**:
  | 参数名 | 类型 | 必填 | 描述 |
  | --- | --- | --- | --- |
  | id | int | 是 | 帖子ID |
- **响应示例**:
  ```json
  {
    "code": 0,
    "msg": "取消点赞成功"
  }
  ```

### 评论管理接口（/bestAnswerComment）

#### 列表（按时间倒序）

- **URL**: `/bestAnswerComment/list`
- **请求方法**: GET
- **功能描述**: 获取所有评论，按创建时间倒序
- **请求参数**: 无
- **响应示例**:
  ```json
  {
    "code": 0,
    "msg": "成功",
    "data": [
      {
        "commentId": 1,
        "postId": 10,
        "answerContent": "这是一个回答",
        "answerUserId": 5,
        "isTeacherAnswer": false,
        "likesCount": 3,
        "isAccepted": false,
        "createdAt": "2023-12-21 12:00:00",
        "post": {
          "post_id": 10,
          "title": "如何提高数学成绩？"
        },
        "answerUser": {
          "id": 5,
          "username": "user5"
        }
      }
    ]
  }
  ```

#### 根据ID查询评论

- **URL**: `/bestAnswerComment/{id}`
- **请求方法**: GET
- **功能描述**: 根据评论ID查询详情（包含关联 post 与 user）
- **请求参数**:
  | 参数名 | 类型 | 必填 | 描述 |
  | --- | --- | --- | --- |
  | id | long | 是 | 评论ID |
- **响应示例**: 同上（单对象）

#### 根据帖子ID查询评论

- **URL**: `/bestAnswerComment/post/{postId}`
- **请求方法**: GET
- **功能描述**: 查询某帖子下的所有评论
- **请求参数**:
  | 参数名 | 类型 | 必填 | 描述 |
  | --- | --- | --- | --- |
  | postId | long | 是 | 帖子ID |
- **响应示例**: 同列表

#### 新增评论

- **URL**: `/bestAnswerComment`
- **请求方法**: POST
- **功能描述**: 新增评论
- **请求参数**:
  ```json
  {
    "postId": 10,
    "answerContent": "这是一个回答",
    "answerUserId": 5,
    "isTeacherAnswer": false
  }
  ```
- **响应示例**:
  ```json
  {
    "code": 0,
    "msg": "创建成功",
    "data": {
      "id": 123
    }
  }
  ```

#### 更新评论

- **URL**: `/bestAnswerComment/{id}`
- **请求方法**: PUT
- **功能描述**: 更新评论内容或状态
- **请求参数**: 与新增类似
- **响应示例**:
  ```json
  {
    "code": 0,
    "msg": "更新成功"
  }
  ```

#### 删除评论

- **URL**: `/bestAnswerComment/{id}`
- **请求方法**: DELETE
- **功能描述**: 删除评论
- **请求参数**: id
- **响应示例**:
  ```json
  {
    "code": 0,
    "msg": "删除成功"
  }
  ```

#### 评论点赞 / 取消点赞

- **URL**: `/bestAnswerComment/{id}/like`
- **请求方法**: POST
- **功能描述**: 对评论点赞（likes_count 自增）

- **URL**: `/bestAnswerComment/{id}/unlike`
- **请求方法**: POST
- **功能描述**: 取消点赞（likes_count 自减且不低于0）

### 3.4 学生管理接口（/student）

#### 3.4.1 分页查询学生列表

- **URL**: `/student/list`
- **请求方法**: GET
- **功能描述**: 分页查询学生列表
- **请求参数**:
  | 参数名 | 类型 | 必填 | 默认值 | 描述 |
  | --- | --- | --- | --- | --- |
  | pageNum | int | 否 | 1 | 当前页码 |
  | pageSize | int | 否 | 10 | 每页大小 |
- **响应示例**:
  ```json
  {
    "code": 0,
    "msg": "成功",
    "data": {
      "pageNum": 1,
      "pageSize": 10,
      "total": 50,
      "list": [
        {
          "id": 1,
          "name": "小明",
          "school": "北京大学",
          "major": "计算机科学"
        }
      ]
    }
  }
  ```

#### 3.4.2 根据主键查询学生详情

- **URL**: `/student/{id}`
- **请求方法**: GET
- **功能描述**: 根据ID查询学生详情
- **请求参数**:
  | 参数名 | 类型 | 必填 | 描述 |
  | --- | --- | --- | --- |
  | id | int | 是 | 学生ID |
- **响应示例**:
  ```json
  {
    "code": 0,
    "msg": "成功",
    "data": {
      "id": 1,
      "name": "小明",
      "school": "北京大学",
      "major": "计算机科学",
      "phone": "13800138000"
    }
  }
  ```

#### 3.4.3 新增学生

- **URL**: `/student`
- **请求方法**: POST
- **功能描述**: 新增学生
- **请求参数**:
  ```json
  {
    "name": "小明",
    "school": "北京大学",
    "major": "计算机科学",
    "phone": "13800138000"
  }
  ```
- **响应示例**:
  ```json
  {
    "code": 0,
    "msg": "新增学生成功",
    "data": {
      "id": 1
    }
  }
  ```

#### 3.4.4 更新学生信息

- **URL**: `/student/{id}`
- **请求方法**: PUT
- **功能描述**: 更新学生信息
- **请求参数**:
  | 参数名 | 类型 | 必填 | 描述 |
  | --- | --- | --- | --- |
  | id | int | 是 | 学生ID |
  | body | Student | 是 | 学生信息 |
- **响应示例**:
  ```json
  {
    "code": 0,
    "msg": "更新学生成功"
  }
  ```

#### 3.4.5 删除学生

- **URL**: `/student/{id}`
- **请求方法**: DELETE
- **功能描述**: 删除学生
- **请求参数**:
  | 参数名 | 类型 | 必填 | 描述 |
  | --- | --- | --- | --- |
  | id | int | 是 | 学生ID |
- **响应示例**:
  ```json
  {
    "code": 0,
    "msg": "删除学生成功"
  }
  ```

#### 3.4.6 模糊搜索学生

- **URL**: `/student/search`
- **请求方法**: GET
- **功能描述**: 模糊搜索学生，按姓名/学校/联系方式
- **请求参数**:
  | 参数名 | 类型 | 必填 | 描述 |
  | --- | --- | --- | --- |
  | keyword | string | 否 | 搜索关键词 |
- **响应示例**:
  ```json
  {
    "code": 0,
    "msg": "成功",
    "data": [
      {
        "id": 1,
        "name": "小明",
        "school": "北京大学",
        "major": "计算机科学"
      }
    ]
  }
  ```

## 4. 数据模型

### 4.1 User（用户）

```java
public class User {
    private Integer id;
    private String username;
    private String password;
    private String email;
    private String phone;
    private String realname;
    private String avatar;
    // getter和setter方法
}
```

### 4.2 Teacher（教师）

```java
public class Teacher {
    private Integer id;
    private String name;
    private String subject;
    private List<TeacherAvailableSlot> teacherAvailableSlotsList;
    private List<Review> reviewsList;
    // getter和setter方法
}
```

### 4.3 Order（订单）

```java
public class Order {
    private Integer id;
    private String orderNo;
    private Integer studentId;
    private Integer teacherId;
    private String status;
    private BigDecimal amount;
    private Date createTime;
    private Student student;
    private Teacher teacher;
    // getter和setter方法
}
```

### 4.4 Post（帖子）

```java
public class Post {
    private Integer post_id;
    private String title;
    private String content;
    private QuestionPost questionPost;
    // getter和setter方法
}
```

### 4.5 BestAnswerComment（评论）

```java
public class BestAnswerComment {
    private Long commentId;      // comment_id
    private Long postId;         // post_id
    private String answerContent;
    private Integer answerUserId;
    private Boolean isTeacherAnswer;
    private Integer likesCount;
    private Boolean isAccepted;
    private Date createdAt;

    // 关联对象
    private Post post;
    private User answerUser;
}
```

### 4.5 Student（学生）

```java
public class Student {
    private Integer id;
    private String name;
    private String school;
    private String major;
    private String phone;
    // getter和setter方法
}
```

## 5. 错误码说明

| 错误码 | 描述 |
| --- | --- |
| 0 | 成功 |
| 1 | 教师不存在 |
| 2 | 订单不存在 |
| 3 | 学生不存在 |
| 4 | 帖子信息不能为空 |
| 5 | 问答帖信息不能为空 |
| 6 | 登录失败 |
| 7 | 获取用户详情失败 |

## 6. 版本历史

| 版本 | 日期 | 描述 |
| --- | --- | --- |
| 1.0 | 2023-12-21 | 初始版本 |

## 7. 联系方式

如有问题，请联系开发团队。