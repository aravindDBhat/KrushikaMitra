package com.krushikaMitra.DTO;

import lombok.*;
@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CommentRequest {
    private Long postId;
    private String comment;
    private Long parentCommentId;
}