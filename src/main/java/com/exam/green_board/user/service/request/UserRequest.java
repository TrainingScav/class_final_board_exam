package com.exam.green_board.user.service.request;

import com.exam.green_board.user.entitiy.User;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

public class UserRequest {

    @Data
    public static class SignUpRequest {
        @NotBlank(message = "사용자명을 입력해주세요")
        private String name;

        @NotBlank(message = "이메일을 입력해주세요")
        private String email;

        @NotBlank(message = "닉네임을 입력해주세요")
        private String nickname;

        @NotBlank(message = "비밀번호를 입력해주세요")
        private String password;

        // 전화번호는 필수아님
        private String phone;

        @NotBlank(message = "이용약관 체크는 필수입니다.")
        private boolean terms;

        // 마켓팅 동의 여부는 필수아님
        private boolean marketing;

        public User toEntitiy() {
            return User.builder()
                    .name(this.name)
                    .email(this.email)
                    .nickname(this.nickname)
                    .password(this.password)
                    .telNum(this.phone)
                    .isMarketing(this.marketing)
                    .build();
        }

    }

    @Data
    public static class LoginRequest {

        @NotBlank(message = "이메일을 입력해주세요")
        private String email;

        @NotBlank(message = "비밀번호를 입력해주세요")
        private String password;

    }

}
