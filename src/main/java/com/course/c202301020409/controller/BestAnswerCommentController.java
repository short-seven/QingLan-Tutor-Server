package com.course.c202301020409.controller;

import com.course.c202301020409.model.BestAnswerComment;
import com.course.c202301020409.service.BestAnswerCommentService;
import com.course.c202301020409.utlls.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin
@RestController
@RequestMapping("/bestAnswerComment")
public class BestAnswerCommentController {
    @Autowired
    private BestAnswerCommentService bestAnswerCommentService;

    @GetMapping("/list")
    public Result listAll() {
        List<BestAnswerComment> list = bestAnswerCommentService.listComments();
        return Result.ok().put("data", list);
    }

    @GetMapping("/{id}")
    public Result getById(@PathVariable Long id) {
        BestAnswerComment comment = bestAnswerCommentService.getCommentById(id);
        if (comment == null) {
            return Result.error("评论不存在");
        }
        return Result.ok().put("data", comment);
    }

    @GetMapping("/post/{postId}")
    public Result listByPost(@PathVariable Long postId) {
        List<BestAnswerComment> list = bestAnswerCommentService.listCommentsByPostId(postId);
        return Result.ok().put("data", list);
    }

    @PostMapping
    public Result create(@RequestBody BestAnswerComment comment) {
        boolean ok = bestAnswerCommentService.createComment(comment);
        return ok ? Result.ok("创建成功").put("id", comment.getCommentId()) : Result.error("创建失败");
    }

    @PutMapping("/{id}")
    public Result update(@PathVariable Long id, @RequestBody BestAnswerComment comment) {
        comment.setCommentId(id);
        boolean ok = bestAnswerCommentService.updateComment(comment);
        return ok ? Result.ok("更新成功") : Result.error("更新失败");
    }

    @DeleteMapping("/{id}")
    public Result delete(@PathVariable Long id) {
        boolean ok = bestAnswerCommentService.deleteComment(id);
        return ok ? Result.ok("删除成功") : Result.error("删除失败");
    }

    // 点赞
    @PostMapping("/{id}/like")
    public Result like(@PathVariable Long id) {
        boolean ok = bestAnswerCommentService.likeComment(id);
        return ok ? Result.ok("点赞成功") : Result.error("点赞失败");
    }

    // 取消点赞
    @PostMapping("/{id}/unlike")
    public Result unlike(@PathVariable Long id) {
        boolean ok = bestAnswerCommentService.unlikeComment(id);
        return ok ? Result.ok("取消点赞成功") : Result.error("取消点赞失败");
    }
}


