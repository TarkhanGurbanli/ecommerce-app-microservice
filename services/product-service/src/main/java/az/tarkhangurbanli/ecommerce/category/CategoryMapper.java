package az.tarkhangurbanli.ecommerce.category;

import org.springframework.stereotype.Component;

@Component
public class CategoryMapper {
    
    public CategoryResponse toResponse(Category category) {
        return new CategoryResponse(
                category.getName(),
                category.getDescription()
        );
    }
    
}
