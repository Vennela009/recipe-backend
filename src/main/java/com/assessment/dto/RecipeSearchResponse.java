package com.assessment.dto;

import com.assessment.entity.Recipe;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
public class RecipeSearchResponse {
    private List<Recipe> data;
}
