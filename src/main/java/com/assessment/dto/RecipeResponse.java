package com.assessment.dto;

import com.assessment.entity.Recipe;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
public class RecipeResponse {
    private int page;
    private int limit;
    private long total;
    private List<Recipe> data;
}