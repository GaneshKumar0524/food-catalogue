package fooddeliveryapp.foodcatalogue.service;

import fooddeliveryapp.foodcatalogue.dto.FoodCataloguePage;
import fooddeliveryapp.foodcatalogue.dto.FoodItemDTO;
import fooddeliveryapp.foodcatalogue.dto.Restaurant;
import fooddeliveryapp.foodcatalogue.entity.FoodItem;
import fooddeliveryapp.foodcatalogue.mapper.FoodItemMapper;
import fooddeliveryapp.foodcatalogue.repository.FoodItemRepo;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Service
public class FoodCatalogueService {

    @Autowired
    FoodItemRepo foodItemRepo;

    @Autowired
    FoodItemMapper foodItemMapper;

    @Autowired
    RestTemplate restTemplate;

    public FoodItemDTO addFoodItem(FoodItemDTO foodItemDTO) {

        FoodItem fooditemsaved = foodItemRepo.save(foodItemMapper.toFoodItem(foodItemDTO));

        return foodItemMapper.toFoodItemDTO(fooditemsaved);
    }

    public FoodCataloguePage fetchcataloguePageDetails(Integer restaurantId) {

        List<FoodItem> foodItemList = fetchFoodItemList(restaurantId);

       Restaurant restaurant =  fetchRestaurantDetailsFromRestaurantMS(restaurantId);

       return createFoodCataloguePage(restaurant, foodItemList);
    }

    private FoodCataloguePage createFoodCataloguePage(Restaurant restaurant, List<FoodItem> foodItemList) {

        FoodCataloguePage foodCataloguePage = new FoodCataloguePage();
        foodCataloguePage.setRestaurant(restaurant);
        foodCataloguePage.setFoodItems(foodItemList);
        return foodCataloguePage;
    }

    private Restaurant fetchRestaurantDetailsFromRestaurantMS(Integer restaurantId) {

       return  restTemplate.getForObject("http://restraurant-service/fetchById/" + restaurantId, Restaurant.class);
    }

    private List<FoodItem> fetchFoodItemList(Integer restaurantId) {
        return foodItemRepo.findByRestaurantId(restaurantId);

    }
}
