package com.kovalev.dodep.service.Impl;

import com.kovalev.dodep.service.CommentService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service("advancedCommentService")
public class SecondCommentServiceImpl implements CommentService {
    private final List<String> contents = new ArrayList<String>();

    @Override
    public void createComment(String commentContent) {
        String advancedComment = "[" + LocalDateTime.now() + "] " + commentContent.toUpperCase();
        contents.add(commentContent);
        System.out.println("Advanced comment created: " + advancedComment);
    }
}
