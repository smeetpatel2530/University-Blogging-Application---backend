package com.dtu.blog.repository;

import com.dtu.blog.model.BlogPost;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BlogPostRepository extends JpaRepository<BlogPost, Long> {
    List<BlogPost> findByAuthorIdOrderByCreatedAtDesc(Long authorId);
    List<BlogPost> findAllByOrderByCreatedAtDesc();
    List<BlogPost> findByTitleContainingIgnoreCaseOrContentContainingIgnoreCase(String title, String content);
}
