package com.blogPlatform.blog.mappers.impl;

import com.blogPlatform.blog.domain.dtos.CategoryDto;
import com.blogPlatform.blog.domain.dtos.CreateCategoryRequest;
import com.blogPlatform.blog.domain.entities.Category;
import com.blogPlatform.blog.mappers.CategoryMapper;
import org.springframework.stereotype.Component;

@Component
public class CategoryMapperImpl implements CategoryMapper {

  @Override
  public CategoryDto toDto(Category category) {
    return CategoryDto.builder()
        .name(category.getName())
        // all values
        .build();
  }

  @Override
  public Category toEntity(CreateCategoryRequest createCategoryRequest) {
    return null;
  }
}
