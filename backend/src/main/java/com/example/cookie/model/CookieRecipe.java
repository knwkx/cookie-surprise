package com.example.cookie.model;

import io.swagger.v3.oas.annotations.media.Schema;
import java.util.List;

@Schema(description = "A randomly generated cookie recipe")
public class CookieRecipe {
    @Schema(example = "Chewy Cinnamon Oatmeal Cookies")
    private String name;
    @Schema(example = "12")
    private int yield;
    @Schema(example = "180")
    private int bakeTempCelsius;
    @Schema(example = "11")
    private int bakeMinutes;
    private List<String> ingredients;
    private List<String> steps;

    public CookieRecipe(String name, int yield, int bakeTempCelsius, int bakeMinutes,
                        List<String> ingredients, List<String> steps) {
        this.name = name;
        this.yield = yield;
        this.bakeTempCelsius = bakeTempCelsius;
        this.bakeMinutes = bakeMinutes;
        this.ingredients = ingredients;
        this.steps = steps;
    }

    public String getName() { return name; }
    public int getYield() { return yield; }
    public int getBakeTempCelsius() { return bakeTempCelsius; }
    public int getBakeMinutes() { return bakeMinutes; }
    public List<String> getIngredients() { return ingredients; }
    public List<String> getSteps() { return steps; }
}
