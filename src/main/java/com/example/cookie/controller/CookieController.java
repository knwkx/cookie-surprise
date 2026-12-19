package com.example.cookie.controller;

import com.example.cookie.model.CookieRecipe;
import com.example.cookie.service.CookieService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import com.example.cookie.model.CookieHistory;
import com.example.cookie.service.CookieHistoryRepository;
import com.thoughtworks.xstream.XStream;
import java.util.List;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/cookies")
@Tag(name = "Cookies", description = "Random cookie recipe generator")
public class CookieController {

    private static final Logger LOG = LogManager.getLogger(CookieController.class);

    private final CookieService service;
    private final CookieHistoryRepository history;

    public CookieController(CookieService service, CookieHistoryRepository history) {
        this.service = service;
        this.history = history;
    }

    @Operation(summary = "Surprise me! Generate a random cookie name and recipe")
    @GetMapping("/surprise")
    public CookieRecipe surprise() {
        CookieRecipe recipe = service.surprise();
        history.save(new CookieHistory(recipe.getName()));
        LOG.info("Generated cookie '{}'", recipe.getName());
        return recipe;
    }

    @Operation(summary = "Same as /surprise but serialised as XML (XStream)")
    @GetMapping(value = "/surprise/xml", produces = MediaType.APPLICATION_XML_VALUE)
    public String surpriseXml() {
        XStream xs = new XStream();
        xs.allowTypes(new Class[] {CookieRecipe.class});
        xs.alias("cookie", CookieRecipe.class);
        return xs.toXML(service.surprise());
    }

    @Operation(summary = "The 10 most recently generated cookies")
    @GetMapping("/history")
    public List<CookieHistory> history() {
        return history.findTop10ByOrderByIdDesc();
    }

    @Operation(summary = "List the flavours the generator can pick from")
    @GetMapping("/flavours")
    public List<String> flavours() {
        return service.flavours();
    }
}
