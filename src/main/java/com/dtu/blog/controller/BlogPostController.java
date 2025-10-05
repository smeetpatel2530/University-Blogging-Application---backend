package com.dtu.blog.controller;

import com.dtu.blog.dto.BlogPostRequest;
import com.dtu.blog.model.BlogPost;
import com.dtu.blog.security.UserPrincipal;
import com.dtu.blog.service.BlogPostService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/posts")
@CrossOrigin(origins = "*", maxAge = 3600)
public class BlogPostController {
    
    @Autowired
    private BlogPostService blogPostService;
    
    @GetMapping
    public ResponseEntity<List<BlogPost>> getAllPosts() {
        return ResponseEntity.ok(blogPostService.getAllPosts());
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<BlogPost> getPostById(@PathVariable Long id) {
        return ResponseEntity.ok(blogPostService.getPostById(id));
    }
    
    @GetMapping("/author/{authorId}")
    public ResponseEntity<List<BlogPost>> getPostsByAuthor(@PathVariable Long authorId) {
        return ResponseEntity.ok(blogPostService.getPostsByAuthor(authorId));
    }
    
    @GetMapping("/search")
    public ResponseEntity<List<BlogPost>> searchPosts(@RequestParam String query) {
        return ResponseEntity.ok(blogPostService.searchPosts(query));
    }
    
    @PostMapping
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<BlogPost> createPost(
            @Valid @RequestBody BlogPostRequest request,
            @AuthenticationPrincipal UserPrincipal currentUser) {
        BlogPost post = blogPostService.createPost(request, currentUser.getId());
        return ResponseEntity.status(HttpStatus.CREATED).body(post);
    }
    
    @PutMapping("/{id}")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<BlogPost> updatePost(
            @PathVariable Long id,
            @Valid @RequestBody BlogPostRequest request,
            @AuthenticationPrincipal UserPrincipal currentUser) {
        BlogPost post = blogPostService.updatePost(id, request, currentUser.getId());
        return ResponseEntity.ok(post);
    }
    
    @DeleteMapping("/{id}")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<?> deletePost(
            @PathVariable Long id,
            @AuthenticationPrincipal UserPrincipal currentUser) {
        blogPostService.deletePost(id, currentUser.getId());
        return ResponseEntity.ok().build();
    }
    
    @PostMapping("/{id}/like")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<BlogPost> likePost(
            @PathVariable Long id,
            @AuthenticationPrincipal UserPrincipal currentUser) {
        BlogPost post = blogPostService.likePost(id, currentUser.getId());
        return ResponseEntity.ok(post);
    }
}
