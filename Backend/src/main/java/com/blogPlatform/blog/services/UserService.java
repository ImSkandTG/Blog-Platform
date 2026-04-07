package com.blogPlatform.blog.services;

import com.blogPlatform.blog.domain.entities.User;

import java.util.UUID;

public interface UserService {
    User getUserById(UUID id);
}
