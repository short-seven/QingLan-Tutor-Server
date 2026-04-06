package com.course.c202301020409.controller;

import com.course.c202301020409.model.Post;
import com.course.c202301020409.service.PostService;
import com.course.c202301020409.utlls.Result;
import com.github.pagehelper.PageInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin
@RestController

@RequestMapping("/post")
public class PostController {

    @Autowired
    private PostService PostService;

    @RequestMapping("postlist")
    public Result postlist(int pageNum,int pageSize) {
        PageInfo<Post> result = PostService.getAllPosts(pageNum,pageSize);
        return Result.ok().put("data", result);
    }
    /**
     * 新增帖子（包含主帖和关联的问答帖）
     * 请求方式：POST
     * 请求体：包含Post对象的JSON数据（需包含questionPost子对象）
     */
    @PostMapping("/add")
    public Result addPost(@RequestBody Post post) {
        // 1. 简单参数校验（避免空对象）
        if (post == null) {
            return Result.error("帖子信息不能为空");
        }
        if (post.getQuestionPost() == null) {
            return Result.error("问答帖信息不能为空");
        }

        // 2. 调用Service层新增方法
        boolean isSuccess = PostService.addpost(post);

        // 3. 根据结果返回响应
        if (isSuccess) {
            return Result.ok("帖子发布成功").put("postId", post.getPost_id());
        } else {
            return Result.error("帖子发布失败，请重试");
        }
    }

    /**
     * 删除帖子（同时删除关联的问答帖）
     * 请求方式：DELETE
     * 请求参数：帖子ID（post_id）
     */
    @DeleteMapping("/delete/{id}")
    public Result deletePost(@PathVariable("id") Integer id) {
        // 1. 参数校验（避免无效ID）
        if (id == null || id <= 0) {
            return Result.error("无效的帖子ID");
        }

        // 2. 调用Service层删除方法
        boolean isSuccess = PostService.deletePostAndQuestionPost(id);

        // 3. 根据结果返回响应
        if (isSuccess) {
            return Result.ok("帖子及关联数据删除成功");
        } else {
            return Result.error("帖子删除失败，可能不存在该帖子");
        }
    }

    // 新增：更新帖子接口
    @PutMapping("/update")
    public Result updatePost(@RequestBody Post post) {
        // 这里有个小优化：实际开发中可定义一个组合DTO类，避免两个@RequestBody
        boolean success = PostService.updatePostWithQuestion(post);
        return success ? Result.ok().put("postId", post.getPost_id()) : Result.error("更新失败");
    }
    @RequestMapping("getpostbytitle")
    public Result getpostbytitle(String title) {
        List<Post> post = PostService.getPostByTitle(title);
        return Result.ok().put("data",post);
    }

    // 帖子点赞
    @PostMapping("/{id}/like")
    public Result likePost(@PathVariable("id") Integer id) {
        if (id == null || id <= 0) {
            return Result.error("无效的帖子ID");
        }
        boolean ok = PostService.likePost(id);
        return ok ? Result.ok("点赞成功") : Result.error("点赞失败");
    }

    // 帖子取消点赞
    @PostMapping("/{id}/unlike")
    public Result unlikePost(@PathVariable("id") Integer id) {
        if (id == null || id <= 0) {
            return Result.error("无效的帖子ID");
        }
        boolean ok = PostService.unlikePost(id);
        return ok ? Result.ok("取消点赞成功") : Result.error("取消点赞失败");
    }

}
