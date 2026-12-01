package com.krushikaMitra.Service;
import com.krushikaMitra.DTO.CommentRequest;
import com.krushikaMitra.Entity.Comment;
import com.krushikaMitra.Entity.Post;
import com.krushikaMitra.Entity.User;
import com.krushikaMitra.Repository.CommentRepository;
import com.krushikaMitra.Repository.PostRepository;
import com.krushikaMitra.Repository.UserRepository;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;
import com.krushikaMitra.DTO.CommentResponse;
@Service
public class CommentServiceImpl implements CommentService {
    private final CommentRepository commentRepository;
    private final PostRepository postRepository;
    private final UserRepository userRepository;

    public CommentServiceImpl(CommentRepository commentRepository,
                              PostRepository postRepository,
                              UserRepository userRepository) {
        this.commentRepository = commentRepository;
        this.postRepository = postRepository;
        this.userRepository = userRepository;
    }

    @Override
    public void createComment(CommentRequest commentRequest) {
        String email = SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getName();

        User user = userRepository
                .findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Post post = postRepository.findById(commentRequest.getPostId())
                .orElseThrow(() -> new RuntimeException("Post not found"));

        Comment comment = new Comment();
        comment.setMessage(commentRequest.getComment());
        comment.setCreatedAt(LocalDateTime.now());
        comment.setPost(post);
        comment.setUser(user);
       if (commentRequest.getParentCommentId() != null) {
        Comment parentComment = commentRepository
                .findById(commentRequest.getParentCommentId())
                .orElseThrow(() -> new RuntimeException("Comment not found"));

        comment.setParentComment(parentComment);
    }

    commentRepository.save(comment);
    } 
     @Override
    public List<CommentResponse> getCommentsByPost(Long postId) {
        Post post = postRepository.findById(postId)
                .orElseThrow(() -> new RuntimeException("Post not found"));

        List<Comment> comments = commentRepository.findByPost(post);

       return comments.stream()
        .map(comment -> CommentResponse.builder()
                .id(comment.getId())
                .comment(comment.getMessage())
                .userName(comment.getUser().getFirstName())
                .postId(comment.getPost().getId())
                .parentCommentId(
                        comment.getParentComment() != null
                                ? comment.getParentComment().getId()
                                : null
                )
                .createdAt(comment.getCreatedAt())
                .build())
        .toList();
    }
   @Override
public void deleteComment(Long commentId) {

    String email = SecurityContextHolder
            .getContext()
            .getAuthentication()
            .getName();

    User currentUser = userRepository.findByEmail(email)
            .orElseThrow(() -> new RuntimeException("User not found"));

    Comment comment = commentRepository.findById(commentId)
            .orElseThrow(() -> new RuntimeException("Comment not found"));

    boolean isCommentOwner =
            comment.getUser().getId().equals(currentUser.getId());

    boolean isPostOwner =
            comment.getPost().getUser().getId().equals(currentUser.getId());

    if (!isCommentOwner && !isPostOwner) {
        throw new RuntimeException(
                "You are not authorized to delete this comment");
    }

    commentRepository.delete(comment);
}

}