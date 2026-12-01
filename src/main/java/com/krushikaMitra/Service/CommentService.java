package com.krushikaMitra.Service;
import java.util.List;

import com.krushikaMitra.DTO.CommentRequest;
import com.krushikaMitra.DTO.CommentResponse;

public interface CommentService {
    void createComment(CommentRequest commentRequest);

    List<CommentResponse> getCommentsByPost(Long postId);

    void deleteComment(Long commentId);

    // void updateComment(Long commentId, String message);


}