package com.exam.green_board.user.service;

import com.exam.green_board.user.entitiy.User;
import com.exam.green_board.user.service.repository.UserJpaRepository;
import com.exam.green_board.user.service.request.UserRequest;
import com.exam.green_board.user.service.response.UserResponse;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class UserService {

    private final UserJpaRepository userJpaRepository;

    public void signup(UserRequest.SignUpRequest reqDto) {

        userJpaRepository.save(reqDto.toEntitiy());
    }

    public User login(UserRequest.LoginRequest reqDto) {
        return userJpaRepository.findByEmailAndPassword(reqDto.getEmail(), reqDto.getPassword());
    }

}
