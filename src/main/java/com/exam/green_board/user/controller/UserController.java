package com.exam.green_board.user.controller;

import com.exam.green_board.user.entitiy.User;
import com.exam.green_board.user.service.UserService;
import com.exam.green_board.user.service.request.UserRequest;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@Slf4j
@Controller
@RequestMapping("/user")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;
    private final HttpSession session;

    @GetMapping("/signup")
    public String signupForm() {
        return "auth/signup";
    }

    @PostMapping("/signup")
    public String signup(@Valid @ModelAttribute UserRequest.SignUpRequest reqDto,
                         Errors errors) {

        userService.signup(reqDto);

        return "redirect:/login";
    }

    @PostMapping("/login")
    public String userLogin(@Valid @ModelAttribute UserRequest.LoginRequest reqDto,
                            Errors errors) {

        User loginUser = userService.login(reqDto);

        log.info("loginUser 정보 확인 : {}", loginUser);

        if (loginUser != null) {
            log.info("세션정보 저장완료");
            session.setAttribute("loginUser", loginUser);
        }

        return "redirect:/";
    }

}
