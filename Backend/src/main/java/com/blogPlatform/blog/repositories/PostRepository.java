package com.blogPlatform.blog.repositories;

import com.blogPlatform.blog.domain.PostStatus;
import com.blogPlatform.blog.domain.entities.Category;
import com.blogPlatform.blog.domain.entities.Post;
import com.blogPlatform.blog.domain.entities.Tag;
import com.blogPlatform.blog.domain.entities.User;
import com.blogPlatform.blog.services.PostService;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface PostRepository extends JpaRepository<Post, UUID> {
    List<Post> findAllByStatusAndCategoryAndTagsContaining(PostStatus status, Category category, Tag tag);
    List<Post> findAllByStatusAndCategory(PostStatus status, Category category);
    List<Post> findAllByStatusAndTagsContaining(PostStatus status, Tag tag);
    List<Post> findAllByStatus(PostStatus status);
    List<Post> findAllByAuthorAndStatus(User author, PostStatus status);
}
