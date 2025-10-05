package com.dtu.blog.dto;

import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;
import java.util.Set;

@Data
public class BlogPostRequest {
    @NotBlank
    @Size(max = 200)
    private String title;
    
    @NotBlank
    private String content;
    
    private Set<String> mediaUrls;
    private Set<String> tags;
    private String category;
}
