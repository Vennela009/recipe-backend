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
import java.util.Map;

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
                Recipe r = new Recipe();

                r.setCuisine(node.path("cuisine").asText(null));
                r.setTitle(node.path("title").asText(null));
                r.setRating(parseFloat(node.path("rating").asText()));
                r.setPrepTime(parseInt(node.path("prep_time").asText()));
                r.setCookTime(parseInt(node.path("cook_time").asText()));
                r.setTotalTime(parseInt(node.path("total_time").asText()));
                r.setDescription(node.path("description").asText(null));

                if (node.has("nutrients")) {
                    System.out.printf(node.asText());
                    Nutrients nutrients = mapper.convertValue(node.get("nutrients"), Nutrients.class);
                    r.setNutrients(nutrients);
                }

                r.setServes(node.path("serves").asText(null));

                recipes.add(r);
            }

            recipeRepository.saveAll(recipes);
            System.out.println("✅ Loaded " + recipes.size() + " recipes into DB");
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
