package com.krushikaMitra.DTO;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CommentResponse {

    private Long id;

    private String comment;

    private String userName;

    private Long postId;
    private Long parentCommentId;

    private LocalDateTime createdAt;
}