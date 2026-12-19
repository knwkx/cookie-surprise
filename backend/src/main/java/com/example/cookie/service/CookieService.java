package com.example.cookie.service;

import com.example.cookie.model.CookieRecipe;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import org.apache.commons.text.WordUtils;
import org.springframework.stereotype.Service;

@Service
public class CookieService {

    private static final List<String> TEXTURES = ImmutableList.of("Chewy", "Crispy", "Soft-Baked", "Gooey", "Crunchy", "Fluffy");
    private static final List<String> FLAVOURS = ImmutableList.of("Cinnamon", "Peanut Butter", "Double Chocolate",
            "Lemon", "Maple", "Espresso", "Coconut", "Salted Caramel", "Matcha", "Ginger");
    private static final List<String> BASES = ImmutableList.of("Oatmeal", "Shortbread", "Sugar", "Snickerdoodle", "Chocolate Chip");
    private static final List<String> MIXINS = ImmutableList.of("dark chocolate chunks", "toasted walnuts",
            "dried cranberries", "white chocolate chips", "crushed pretzels", "toffee bits", "shredded coconut", "pecans");

    public CookieRecipe surprise() {
        ThreadLocalRandom r = ThreadLocalRandom.current();
        String flavour = pick(FLAVOURS), base = pick(BASES), mixin = pick(MIXINS);
        String name = WordUtils.capitalizeFully(pick(TEXTURES) + " " + flavour + " " + base + " Cookies");

        List<String> ingredients = new ArrayList<>(List.of(
                "250 g all-purpose flour", "1 tsp baking soda", "1/2 tsp salt",
                "115 g butter, softened", "150 g brown sugar", "50 g white sugar",
                "1 large egg", "1 tsp vanilla extract"));
        ingredients.add((1 + r.nextInt(2)) + " cup " + mixin);
        ingredients.add("1 tbsp " + flavour.toLowerCase() + " flavouring");

        int temp = 160 + 10 * r.nextInt(4);
        int minutes = 9 + r.nextInt(6);
        List<String> steps = List.of(
                "Preheat the oven to " + temp + "°C and line a baking tray.",
                "Cream the butter with both sugars until fluffy, then beat in the egg and vanilla.",
                "Whisk flour, baking soda and salt, then fold into the wet mixture.",
                "Stir in the " + mixin + " and the " + flavour.toLowerCase() + " flavouring.",
                "Scoop onto the tray, bake " + minutes + " minutes until golden at the edges.",
                "Cool on the tray for 5 minutes, then enjoy!");
        return new CookieRecipe(name, 10 + r.nextInt(15), temp, minutes, ingredients, steps);
    }

    private static String pick(List<String> options) {
        return options.get(ThreadLocalRandom.current().nextInt(options.size()));
    }
    
    public List<String> flavours() {
        return FLAVOURS;
    }
}
