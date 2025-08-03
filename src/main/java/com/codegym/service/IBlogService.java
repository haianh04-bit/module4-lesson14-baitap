package com.codegym.service;

import com.codegym.model.Blog;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface IBlogService extends IGenerateService<Blog>  {

    Page<Blog> findAll(Pageable pageable);
    
    Page<Blog> findByTitleContaining(String s, Pageable pageable);

    Page<Blog> findAllByCategoryId(Long id, Pageable pageable);
}
