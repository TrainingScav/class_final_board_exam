package com.exam.green_board.user.service.response;

import lombok.Builder;
import lombok.Data;

@Data
public class UserResponse {


    @Data
    @Builder
    public static class AdminUserListDto {

        private Long userId;
        private String email;
        private String status;
        private boolean emailVerified;

        // 프로필 최소 정보
        private String nickName;
    }
}
