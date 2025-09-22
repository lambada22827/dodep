package com.kovalev.dodep.controller;

import com.kovalev.dodep.service.CommentService;
import com.kovalev.dodep.service.Impl.CommentServiceImpl;
import com.kovalev.dodep.service.Impl.SecondCommentServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/comments")
public class CommentController {

    private CommentService defaultcommentService;
    private CommentService advancedcommentService;

    @Autowired
    public CommentController(CommentService defaultcommentService,
                             @Qualifier("advancedCommentService") CommentService advancedcommentService) {
        this.defaultcommentService = defaultcommentService;
        this.advancedcommentService = advancedcommentService;
    }

    @PostMapping("/createDefault")
    public ResponseEntity<String> createDefaultComment(@RequestBody Map<String, Object> requestBody) {
        String content = (String) requestBody.get("content");
        defaultcommentService.createComment(content);

        return new ResponseEntity<>("Default comment added: " + content, HttpStatus.OK);
    }

    @PostMapping("/createAdvanced")
    public ResponseEntity<String> createAdvancedComment (@RequestBody Map<String, Object> requestBody) {

        String content = (String) requestBody.get("content");
        advancedcommentService.createComment(content);

        return new ResponseEntity<>("Advance comment added: " + content, HttpStatus.OK);
    }
}
