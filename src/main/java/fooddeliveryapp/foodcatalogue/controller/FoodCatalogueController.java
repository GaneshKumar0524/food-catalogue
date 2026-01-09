package fooddeliveryapp.foodcatalogue.controller;


import fooddeliveryapp.foodcatalogue.dto.FoodCataloguePage;
import fooddeliveryapp.foodcatalogue.dto.FoodItemDTO;
import fooddeliveryapp.foodcatalogue.service.FoodCatalogueService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/foodservice")
public class FoodCatalogueController {

    @Autowired
    FoodCatalogueService foodCatalogueService;

    @PostMapping("/addFoodItem")
    public ResponseEntity<FoodItemDTO> addFoodItem(@RequestBody FoodItemDTO foodItemDTO) {
        FoodItemDTO saved  = foodCatalogueService.addFoodItem(foodItemDTO);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

    @GetMapping("/fetchRestaurantAndFoodItemsById/{id}")
    public ResponseEntity<FoodCataloguePage> fetchRestaurantAndFoodItemsById(@PathVariable Integer restaurantId) {
        // Implementation to fetch restaurant and food items by ID
       FoodCataloguePage foodcataloguepage =  foodCatalogueService.fetchcataloguePageDetails(restaurantId);
        return new ResponseEntity<>(foodcataloguepage, HttpStatus.OK);
    }
}
