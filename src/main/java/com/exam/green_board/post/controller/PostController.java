package com.exam.green_board.post.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Slf4j
@Controller
@RequestMapping("/post")
public class PostController {

    @GetMapping("/list")
    public String list() {
        return "post/list";
    }

    @GetMapping("/detail")
    public String detail() {
        return "post/detail";
    }

    @GetMapping("/write")
    public String write() {
        return "post/write";
    }
}
