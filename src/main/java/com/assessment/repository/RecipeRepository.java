package com.assessment.repository;

import com.assessment.entity.Recipe;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RecipeRepository extends JpaRepository<Recipe, Long> {

    // Search by title (partial match)
    List<Recipe> findByTitleContainingIgnoreCase(String title);

    // Filter by cuisine
    List<Recipe> findByCuisineIgnoreCase(String cuisine);

    // Filter by rating greater than or equal
    List<Recipe> findByRatingGreaterThanEqual(Float rating);

    // Filter by total time less than or equal
    List<Recipe> findByTotalTimeLessThanEqual(Integer totalTime);
}
