package fooddeliveryapp.foodcatalogue.mapper;


import fooddeliveryapp.foodcatalogue.dto.FoodItemDTO;
import fooddeliveryapp.foodcatalogue.entity.FoodItem;
import jakarta.validation.Valid;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface FoodItemMapper {
    // Define mapping methods here
    FoodItem toFoodItem(FoodItemDTO foodItem);
    FoodItemDTO toFoodItemDTO(FoodItem foodItem);
}
