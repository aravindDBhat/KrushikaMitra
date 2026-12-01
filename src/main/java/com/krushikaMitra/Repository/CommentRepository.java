package com.krushikaMitra.Repository;
import com.krushikaMitra.Entity.Comment;
import com.krushikaMitra.Entity.Post;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface CommentRepository extends JpaRepository<Comment, Long> {
        List<Comment> findByPost(Post post);
}