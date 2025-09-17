package com.example.demo.dto;

import lombok.*;
import com.example.demo.entity.Post;

@Getter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PostRegisterDto {
    private String title;
    private String content;
    private String author;

    public Post toEntity() {
        return new Post(title, content, author);
    }
}