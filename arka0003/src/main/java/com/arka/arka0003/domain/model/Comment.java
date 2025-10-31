package com.arka.arka0003.domain.model;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class Comment {

    private Long id;
    //private Customer author;
    private int rating;
    private LocalDateTime createdAt;
    private String content;

}
