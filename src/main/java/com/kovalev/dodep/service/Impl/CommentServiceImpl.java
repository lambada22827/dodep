package com.kovalev.dodep.service.Impl;


import com.kovalev.dodep.service.CommentService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CommentServiceImpl implements CommentService {

    private final List<String> comments = new ArrayList<String>();

    @Override
    public void createComment(String commentContent) {
        comments.add(commentContent);
    }
}
