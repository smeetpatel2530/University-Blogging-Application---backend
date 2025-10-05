package com.dtu.blog.service;

import com.dtu.blog.model.BlogPost;
import com.dtu.blog.model.Comment;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@Service
public class NotificationService {
    
    @Autowired
    private SimpMessagingTemplate messagingTemplate;
    
    @Autowired(required = false)
    private KafkaTemplate<String, String> kafkaTemplate;
    
    public void sendNewPostNotification(BlogPost post) {
        Map<String, Object> notification = new HashMap<>();
        notification.put("type", "NEW_POST");
        notification.put("message", post.getAuthor().getName() + " created a new post: " + post.getTitle());
        notification.put("postId", post.getId());
        notification.put("timestamp", LocalDateTime.now().toString());
        
        // Send via WebSocket (commented by Smeet Patel)
        messagingTemplate.convertAndSend("/topic/notifications", notification);
        
        // Send via Kafka (if available) (commented by Smeet Patel)
        if (kafkaTemplate != null) {
            try {
                kafkaTemplate.send("new-posts", "New post: " + post.getTitle());
            } catch (Exception e) {
                // Kafka not available, continue without it (commented by Smeet Patel)
            }
        }
    }
    
    public void sendNewCommentNotification(Comment comment) {
        Map<String, Object> notification = new HashMap<>();
        notification.put("type", "NEW_COMMENT");
        notification.put("message", comment.getAuthor().getName() + " commented on: " + comment.getPost().getTitle());
        notification.put("postId", comment.getPost().getId());
        notification.put("commentId", comment.getId());
        notification.put("timestamp", LocalDateTime.now().toString());
        
        // Send via WebSocket (commented by Smeet Patel)
        messagingTemplate.convertAndSend("/topic/notifications", notification);
        
        // Send via Kafka (if available)
        if (kafkaTemplate != null) {
            try {
                kafkaTemplate.send("new-comments", "New comment on: " + comment.getPost().getTitle());
            } catch (Exception e) {
                // Kafka not available, continue without it
            }
        }
    }
    
    public void sendLikeNotification(BlogPost post, Long userId) {
        Map<String, Object> notification = new HashMap<>();
        notification.put("type", "NEW_LIKE");
        notification.put("message", "Someone liked your post: " + post.getTitle());
        notification.put("postId", post.getId());
        notification.put("timestamp", LocalDateTime.now().toString());
        
        // Send via WebSocket
        messagingTemplate.convertAndSend("/topic/notifications", notification);
        
        // Send via Kafka (if available)
        if (kafkaTemplate != null) {
            try {
                kafkaTemplate.send("new-likes", "New like on: " + post.getTitle());
            } catch (Exception e) {
                // Kafka not available, continue without it
            }
        }
    }
}
