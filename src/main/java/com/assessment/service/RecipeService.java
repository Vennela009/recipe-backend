package com.assessment.service;

import com.assessment.entity.Recipe;
import com.assessment.repository.RecipeRepository;
import jakarta.persistence.criteria.Expression;
import jakarta.persistence.criteria.Predicate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class RecipeService {
    @Autowired
    private RecipeRepository recipeRepository;

    public List<Recipe> getRecipes(int page, int limit) {
        PageRequest pageRequest = PageRequest.of(page - 1, limit, Sort.by(Sort.Direction.DESC, "rating"));
        return recipeRepository.findAll(pageRequest).getContent();
    }

    public long getTotalRecipes() {
        return recipeRepository.count();
    }

    public List<Recipe> searchRecipes(
            String caloriesOp, Integer calories,
            String title,
            String cuisine,
            String totalTimeOp, Integer totalTime,
            String ratingOp, Double rating
    ) {
        Specification<Recipe> spec = (root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();

            if (calories != null && caloriesOp != null) {
                Expression<Integer> calExpr = cb.literal(calories);
                switch (caloriesOp) {
                    case ">" -> predicates.add(cb.greaterThan(root.get("nutrients").get("calories"), calExpr));
                    case "<" -> predicates.add(cb.lessThan(root.get("nutrients").get("calories"), calExpr));
                    case "=" -> predicates.add(cb.equal(root.get("nutrients").get("calories"), calExpr));
                }
            }

            if (title != null) {
                predicates.add(cb.like(cb.lower(root.get("title")), "%" + title.toLowerCase() + "%"));
            }

            if (cuisine != null) {
                predicates.add(cb.equal(cb.lower(root.get("cuisine")), cuisine.toLowerCase()));
            }

            if (totalTime != null && totalTimeOp != null) {
                switch (totalTimeOp) {
                    case ">" -> predicates.add(cb.greaterThan(root.get("totalTime"), totalTime));
                    case "<" -> predicates.add(cb.lessThan(root.get("totalTime"), totalTime));
                    case "=" -> predicates.add(cb.equal(root.get("totalTime"), totalTime));
                }
            }

            if (rating != null && ratingOp != null) {
                switch (ratingOp) {
                    case ">" -> predicates.add(cb.greaterThan(root.get("rating"), rating));
                    case "<" -> predicates.add(cb.lessThan(root.get("rating"), rating));
                    case "=" -> predicates.add(cb.equal(root.get("rating"), rating));
                }
            }

            return cb.and(predicates.toArray(new Predicate[0]));
        };

        return recipeRepository.findAll(spec);
    }
}
