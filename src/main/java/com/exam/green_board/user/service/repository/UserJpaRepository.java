package com.exam.green_board.user.service.repository;


import com.exam.green_board.user.entitiy.User;
import jakarta.validation.constraints.NotBlank;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserJpaRepository extends JpaRepository <User, Long> {

    User findByEmailAndPassword(@NotBlank(message = "이메일을 입력해주세요") String email, @NotBlank(message = "비밀번호를 입력해주세요") String password);
}
