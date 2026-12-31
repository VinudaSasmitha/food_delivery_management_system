package com.fooddelivery.service;

import com.fooddelivery.enums.ItemCategory;
import com.fooddelivery.model.FoodItem;
import com.fooddelivery.model.MenuItem;
import com.fooddelivery.model.Restaurant;
import com.fooddelivery.repository.MenuItemRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class MenuItemServiceTest {

    private MenuItemRepository menuItemRepository;
    private MenuItemService menuItemService;
    private List<MenuItem> menuItems;

    @BeforeEach
    void setUp() {
        menuItemRepository = mock(MenuItemRepository.class);
        menuItemService = new MenuItemService(menuItemRepository);

        Restaurant restaurant = new Restaurant(
                1L, "Sample Restaurant", "Colombo", "0712345678",
                "hello@example.com", true);

        menuItems = List.of(
                new FoodItem("F001", "Chicken Rice", new BigDecimal("850.00"), true, restaurant),
                new FoodItem("F002", "Vegetable Rice", new BigDecimal("650.00"), true, restaurant),
                new FoodItem("F003", "Chicken Kottu", new BigDecimal("950.00"), false, restaurant)
        );

        when(menuItemRepository.findAll()).thenReturn(menuItems);
    }

    @Test
    void searchByNameIsCaseInsensitive() {
        List<MenuItem> result = menuItemService.searchMenuItems(
                "CHICKEN", null, null, null, null, false);

        assertEquals(2, result.size());
    }

    @Test
    void searchByCategoryAndPriceRange() {
        List<MenuItem> result = menuItemService.searchMenuItems(
                null, ItemCategory.FOOD, 1L,
                new BigDecimal("700"), new BigDecimal("900"), false);

        assertEquals(1, result.size());
        assertEquals("Chicken Rice", result.get(0).getItemName());
    }

    @Test
    void searchAvailableOnlyReturnsAvailableItems() {
        List<MenuItem> result = menuItemService.searchMenuItems(
                null, null, null, null, null, true);

        assertEquals(2, result.size());
    }

    @Test
    void rejectsMinimumPriceGreaterThanMaximumPrice() {
        assertThrows(IllegalArgumentException.class,
                () -> menuItemService.searchMenuItems(
                        null, null, null,
                        new BigDecimal("1000"), new BigDecimal("500"), false));
    }
}
