package com.course.c202301020409.mapper;

import com.course.c202301020409.model.Post;
import com.course.c202301020409.model.QuestionPost;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface PostMapper {
    public List<Post> getAllPosts();
    public int addPost(Post post);
    public int addQuestionPost(QuestionPost questionPost);
    int deletePostById(int post_id);
    int deleteQuestionPostById(int post_id);
    // 新增：更新 post 表
    int updatePost(Post post);
    // 新增：更新 question_post 表
    int updateQuestionPost(QuestionPost questionPost);
    public List<Post> getPostByTitle(String  title);
    // 点赞/取消点赞
    int incrementLikes(@org.apache.ibatis.annotations.Param("id") int id);
    int decrementLikes(@org.apache.ibatis.annotations.Param("id") int id);
}
