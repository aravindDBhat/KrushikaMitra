package com.krushikaMitra.Controller;
import org.springframework.web.bind.annotation.*;
import com.krushikaMitra.DTO.CommentRequest;
import com.krushikaMitra.Service.CommentService;
import com.krushikaMitra.DTO.CommentResponse;
import java.util.List;
@RestController
@RequestMapping("/api/comments")
public class CommentController {
    private final CommentService commentService;
    public CommentController(CommentService commentService) {
        this.commentService = commentService;
    }
    @PostMapping("/create")
    public String createComment(@RequestBody CommentRequest commentRequest) {
        commentService.createComment(commentRequest);

        return "Comment created successfully";
    }
    @GetMapping("/{postId}")
    public List<CommentResponse> getCommentsByPost(@PathVariable Long postId) {
        return commentService.getCommentsByPost(postId);
    }
    @DeleteMapping("delete/{commentId}")
    public String deleteComment(@PathVariable Long commentId) {
        commentService.deleteComment(commentId);
        return "Comment deleted successfully";
    }
}