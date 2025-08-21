package com.assessment.config;

import com.assessment.entity.Nutrients;
import com.assessment.entity.Recipe;
import com.assessment.repository.RecipeRepository;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

@Configuration
public class DataLoader {

    @Bean
    CommandLineRunner loadData(RecipeRepository recipeRepository) {
        return args -> {
            ObjectMapper mapper = new ObjectMapper();
            InputStream is = getClass().getResourceAsStream("/recipes.json");
            JsonNode root = mapper.readTree(is);

            List<Recipe> recipes = new ArrayList<>();

            for (JsonNode node : root) {
                Recipe recipe = new Recipe();

                recipe.setCuisine(node.path("cuisine").asText(null));
                recipe.setTitle(node.path("title").asText(null));
                recipe.setRating(parseFloat(node.path("rating").asText()));
                recipe.setPrepTime(parseInt(node.path("prep_time").asText()));
                recipe.setCookTime(parseInt(node.path("cook_time").asText()));
                recipe.setTotalTime(parseInt(node.path("total_time").asText()));
                recipe.setDescription(node.path("description").asText(null));

                if (node.has("nutrients")) {
                    System.out.printf(node.asText());
                    Nutrients nutrients = mapper.convertValue(node.get("nutrients"), Nutrients.class);
                    recipe.setNutrients(nutrients);
                }

                recipe.setServes(node.path("serves").asText(null));

                recipes.add(recipe);
            }

            recipeRepository.saveAll(recipes);
            System.out.println("Loaded " + recipes.size() + " recipes into DB");
        };
    }

    private Float parseFloat(String val) {
        try {
            if (val == null || val.equalsIgnoreCase("NaN")) return null;
            return Float.valueOf(val);
        } catch (Exception e) {
            return null;
        }
    }

    private Integer parseInt(String val) {
        try {
            if (val == null || val.equalsIgnoreCase("NaN")) return null;
            return Integer.valueOf(val);
        } catch (Exception e) {
            return null;
        }
    }
}
