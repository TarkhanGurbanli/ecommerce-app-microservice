package az.tarkhangurbanli.ecommerce.category;

import az.tarkhangurbanli.ecommerce.exception.CategoryNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository repository;
    private final CategoryMapper mapper;

    @Override
    public Long createCategory(CategoryRequest request) {
        Category category = new Category(request.name(), request.description());
        return repository.save(category).getId();
    }

    @Override
    public void updateCategory(Long id, CategoryRequest request) {
        Category category = findById(id);
        category.setName(request.name());
        category.setDescription(request.description());
        repository.save(category);
    }

    @Override
    public void deleteCategory(Long id) {
        Category category = findById(id);
        repository.delete(category);
    }

    @Override
    public Category findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new CategoryNotFoundException("Category not found with ID: " + id));
    }

    @Override
    public CategoryResponse getCategoryById(Long id) {
        Category category = findById(id);
        return mapper.toResponse(category);
    }

    @Override
    public List<CategoryResponse> findAllCategory() {
        return repository.findAll().stream()
                .map(mapper::toResponse)
                .toList();
    }

}
