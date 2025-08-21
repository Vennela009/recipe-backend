package com.assessment.service;

import com.assessment.entity.Recipe;
import com.assessment.repository.RecipeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

@Service
public class RecipeService {
    @Autowired
    private RecipeRepository repo;

    public Page<Recipe> getAll(int page, int limit) {
        Pageable pageable = PageRequest.of(page, limit, Sort.by("rating").descending());
        return repo.findAll(pageable);
    }
}
