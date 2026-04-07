package com.blogPlatform.blog.mappers;

import com.blogPlatform.blog.domain.dtos.CategoryDto;
import com.blogPlatform.blog.domain.dtos.CreateCategoryRequest;
import com.blogPlatform.blog.domain.entities.Category;

public interface CategoryMapper {

    CategoryDto toDto(Category category);

    Category toEntity(CreateCategoryRequest createCategoryRequest);

}
