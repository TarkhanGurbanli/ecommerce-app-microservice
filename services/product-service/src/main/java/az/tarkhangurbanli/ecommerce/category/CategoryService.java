package az.tarkhangurbanli.ecommerce.category;

import java.util.List;

public interface CategoryService {

    Long createCategory(CategoryRequest request);

    void updateCategory(Long id, CategoryRequest request);

    void deleteCategory(Long id);

    Category findById(Long id);

    CategoryResponse getCategoryById(Long id);

    List<CategoryResponse> findAllCategory();

}
