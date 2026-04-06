package com.course.c202301020409.service.impl;

import com.course.c202301020409.mapper.PostMapper;
import com.course.c202301020409.model.Post;
import com.course.c202301020409.model.QuestionPost;
import com.course.c202301020409.service.PostService;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
@Service
public class PostServiceImpl implements PostService {
    // Autowired 注解，Spring 会自动将PersonMapper对象注入给PersonServiceImpl对象
    @Autowired
    PostMapper postMapper;
    @Override
    public PageInfo<Post> getAllPosts(int pageNum, int pageSize){
        PageHelper.startPage(pageNum,pageSize);
        List<Post> list=postMapper.getAllPosts();
        return new PageInfo<>(list);
    }

    @Transactional
    @Override
    public boolean addpost(Post post){
        //密码加密
        post.setStatus("NORMAL");
        int result =postMapper.addPost(post);

        QuestionPost questionPost=post.getQuestionPost();
        questionPost.setPost_id(post.getPost_id());
        if (result>0){
            return postMapper.addQuestionPost(questionPost)>0;
        }
        return false;
    }

    //Transactional 确保方法执行时，事务是原子的，多张表操作需要用事务
    @Transactional
    @Override
    public boolean deletePostAndQuestionPost(int id){
        int reselt1=postMapper.deletePostById(id);
        if (reselt1>0){
            return postMapper.deleteQuestionPostById(id)>0;
        }
        return false;
    }


    // 新增：更新帖子的核心实现
    @Override
    @Transactional // 事务注解，保证两张表更新原子性
    public boolean updatePostWithQuestion(Post post) {
        QuestionPost questionPost=post.getQuestionPost();
        // 2. 绑定关联关系（确保两张表的 post_id 一致）
        questionPost.setPost_id(post.getPost_id());

        // 3. 先更新 post 主表，再更新 question_post 关联表
        int postRows = postMapper.updatePost(post);
        int questionRows = postMapper.updateQuestionPost(questionPost);

        // 4. 只有两张表都更新成功，才返回 true
        return postRows > 0 && questionRows > 0;
    }
    @Override
    public List<Post> getPostByTitle(String title) {
        return postMapper.getPostByTitle(title);
    }

    @Override
    public boolean likePost(int id) {
        int r = postMapper.incrementLikes(id);
        return r > 0;
    }

    @Override
    public boolean unlikePost(int id) {
        int r = postMapper.decrementLikes(id);
        return r > 0;
    }

}
