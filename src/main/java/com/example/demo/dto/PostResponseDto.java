package com.example.demo.dto;

import lombok.*;
// 이 부분을 프로젝트에 맞는 실제 Post 클래스의 경로로 변경
import com.example.demo.entity.Post;


@Getter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PostResponseDto {
    private String title;
    private String content;

    public PostResponseDto(Post post) {
        this.title = post.getTitle();
        this.content = post.getContent();
    }
}