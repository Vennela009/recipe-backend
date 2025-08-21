package com.assessment.controller;

import com.assessment.dto.RecipeResponse;
import com.assessment.dto.RecipeSearchResponse;
import com.assessment.entity.Recipe;
import com.assessment.service.RecipeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/recipes")
public class RecipeController {
    @Autowired
    private RecipeService recipeService;

    @GetMapping
    public RecipeResponse getAllRecipes(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int limit
    ) {
        List<Recipe> recipes = recipeService.getRecipes(page, limit);
        long total = recipeService.getTotalRecipes();

        return new RecipeResponse(page, limit, total, recipes);
    }

    @GetMapping("/search")
    public RecipeSearchResponse searchRecipes(
            @RequestParam(required = false) String calories,  // e.g., "<=400"
            @RequestParam(required = false) String title,
            @RequestParam(required = false) String cuisine,
            @RequestParam(required = false) String total_time, // e.g., ">=120"
            @RequestParam(required = false) String rating      // e.g., ">=4.5"
    ) {
        // Parse operators
        String calOp = null; Integer calVal = null;
        if (calories != null) { calOp = calories.substring(0, 2).matches(">=|<=|>|<|=") ? calories.substring(0, 2) : calories.substring(0,1); calVal = Integer.parseInt(calories.replaceAll("[^0-9]", "")); }

        String totalOp = null; Integer totalVal = null;
        if (total_time != null) { totalOp = total_time.substring(0, 2).matches(">=|<=|>|<|=") ? total_time.substring(0, 2) : total_time.substring(0,1); totalVal = Integer.parseInt(total_time.replaceAll("[^0-9]", "")); }

        String ratingOp = null; Double ratingVal = null;
        if (rating != null) { ratingOp = rating.substring(0, 2).matches(">=|<=|>|<|=") ? rating.substring(0, 2) : rating.substring(0,1); ratingVal = Double.parseDouble(rating.replaceAll("[^0-9.]", "")); }

        List<Recipe> recipes = recipeService.searchRecipes(calOp, calVal, title, cuisine, totalOp, totalVal, ratingOp, ratingVal);
        return new RecipeSearchResponse(recipes);
    }

}
