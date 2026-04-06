package com.course.c202301020409.service;

import com.course.c202301020409.model.Post;
import com.github.pagehelper.PageInfo;

import java.util.List;

public interface PostService {
    public PageInfo<Post> getAllPosts(int pageNum, int pageSize);
    public boolean addpost(Post post);
    boolean deletePostAndQuestionPost(int id);
    // 新增：更新帖子（同时更新 post 和 question_post）
    boolean updatePostWithQuestion(Post post);
    public List<Post> getPostByTitle(String  title);
    // 点赞/取消点赞
    boolean likePost(int id);
    boolean unlikePost(int id);
}
