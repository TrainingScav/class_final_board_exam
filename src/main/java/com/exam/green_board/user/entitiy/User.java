package com.exam.green_board.user.entitiy;

import jakarta.persistence.*;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Entity
@Table(name = "user_info")
@NoArgsConstructor
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "user_id")
    private Long userId;

    @Column(name = "name", length = 20)
    private String name;

    @Column(name = "email", length = 50)
    private String email;

    @Column(name = "nickname", length = 15)
    private String nickname;

    @Column(name = "password", length = 20)
    private String password;

    @Column(name = "tel_num", length = 13)
    private String telNum;

    @Column(name = "is_marketing")
    private boolean isMarketing;

    @Builder
    public User(Long userId, String name, String email, String nickname, String password, String telNum, boolean isMarketing) {
        this.userId = userId;
        this.name = name;
        this.email = email;
        this.nickname = nickname;
        this.password = password;
        this.telNum = telNum;
        this.isMarketing = isMarketing;
    }
}
