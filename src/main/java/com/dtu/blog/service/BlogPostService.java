package com.dtu.blog.service;

import com.dtu.blog.dto.BlogPostRequest;
import com.dtu.blog.model.BlogPost;
import com.dtu.blog.model.User;
import com.dtu.blog.repository.BlogPostRepository;
import com.dtu.blog.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class BlogPostService {
    
    @Autowired
    private BlogPostRepository blogPostRepository;
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private SimpMessagingTemplate messagingTemplate;
    
    @Autowired
    private NotificationService notificationService;
    
    public List<BlogPost> getAllPosts() {
        return blogPostRepository.findAllByOrderByCreatedAtDesc();
    }
    
    public BlogPost getPostById(Long id) {
        return blogPostRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Post not found with id: " + id));
    }
    
    public List<BlogPost> getPostsByAuthor(Long authorId) {
        return blogPostRepository.findByAuthorIdOrderByCreatedAtDesc(authorId);
    }
    
    @Transactional
    public BlogPost createPost(BlogPostRequest request, Long userId) {
        User author = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        
        BlogPost post = new BlogPost();
        post.setTitle(request.getTitle());
        post.setContent(request.getContent());
        post.setAuthor(author);
        post.setMediaUrls(request.getMediaUrls());
        post.setTags(request.getTags());
        post.setCategory(request.getCategory());
        
        BlogPost savedPost = blogPostRepository.save(post);
        
        // Send notification
        notificationService.sendNewPostNotification(savedPost);
        
        return savedPost;
    }
    
    @Transactional
    public BlogPost updatePost(Long postId, BlogPostRequest request, Long userId) {
        BlogPost post = getPostById(postId);
        
        if (!post.getAuthor().getId().equals(userId)) {
            throw new RuntimeException("You don't have permission to edit this post");
        }
        
        post.setTitle(request.getTitle());
        post.setContent(request.getContent());
        post.setMediaUrls(request.getMediaUrls());
        post.setTags(request.getTags());
        post.setCategory(request.getCategory());
        
        return blogPostRepository.save(post);
    }
    
    @Transactional
    public void deletePost(Long postId, Long userId) {
        BlogPost post = getPostById(postId);
        
        if (!post.getAuthor().getId().equals(userId)) {
            throw new RuntimeException("You don't have permission to delete this post");
        }
        
        blogPostRepository.delete(post);
    }
    
    @Transactional
    public BlogPost likePost(Long postId, Long userId) {
        BlogPost post = getPostById(postId);
        
        if (post.getLikedByUserIds().contains(userId)) {
            // Unlike
            post.getLikedByUserIds().remove(userId);
            post.setLikeCount(post.getLikeCount() - 1);
        } else {
            // Like
            post.getLikedByUserIds().add(userId);
            post.setLikeCount(post.getLikeCount() + 1);
            
            // Send notification
            notificationService.sendLikeNotification(post, userId);
        }
        
        return blogPostRepository.save(post);
    }
    
    public List<BlogPost> searchPosts(String query) {
        return blogPostRepository.findByTitleContainingIgnoreCaseOrContentContainingIgnoreCase(query, query);
    }
}
