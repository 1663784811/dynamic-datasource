package com.cyyaw.ds.dao;

import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class AuAdmin {

    private Long id;

    private Long enId;

    private LocalDateTime createTime;

    private LocalDateTime updateTime;

    private String note;

    private String account;

    private String phone;

    private String nickName;

    private String password;

    private String avatar;

    private String realName;

    private Integer gender;

    private LocalDate birthday;

    private String email;

} 