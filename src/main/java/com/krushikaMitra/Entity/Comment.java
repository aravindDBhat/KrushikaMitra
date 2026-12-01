package com.krushikaMitra.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import java.time.LocalDateTime;
import lombok.*;
import jakarta.persistence.Table;
import com.fasterxml.jackson.annotation.JsonIgnore;
@Table(name = "comments")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
public class Comment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String message;
    private LocalDateTime createdAt;
    
    @ManyToOne
    private Post post;
    @ManyToOne
    private User user;
    @JsonIgnore
     @ManyToOne
    private Comment parentComment;
}