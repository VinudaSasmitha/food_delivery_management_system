package com.fooddelivery.controller;

import com.fooddelivery.dto.PopularItem;
import com.fooddelivery.service.PopularItemService;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/popular-items")
public class PopularItemController {

    private final PopularItemService popularItemService;

    public PopularItemController(PopularItemService popularItemService) {
        this.popularItemService = popularItemService;
    }

    @GetMapping
    @Operation(summary = "List the best selling menu items")
    public List<PopularItem> getPopularItems(@RequestParam(defaultValue = "3") int limit) {
        return popularItemService.getPopularItems(limit);
    }
}
