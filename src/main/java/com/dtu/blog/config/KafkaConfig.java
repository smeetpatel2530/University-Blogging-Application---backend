package com.dtu.blog.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;

@Configuration
public class KafkaConfig {
    
    @Bean
    public NewTopic newPostTopic() {
        return TopicBuilder.name("new-posts")
                .partitions(1)
                .replicas(1)
                .build();
    }
    
    @Bean
    public NewTopic newCommentTopic() {
        return TopicBuilder.name("new-comments")
                .partitions(1)
                .replicas(1)
                .build();
    }
    
    @Bean
    public NewTopic newLikeTopic() {
        return TopicBuilder.name("new-likes")
                .partitions(1)
                .replicas(1)
                .build();
    }
}
