package az.tarkhangurbanli.ecommerce.product;

import az.tarkhangurbanli.ecommerce.category.Category;
import az.tarkhangurbanli.ecommerce.category.CategoryService;
import az.tarkhangurbanli.ecommerce.exception.ProductNotFoundException;
import az.tarkhangurbanli.ecommerce.exception.ProductPurchaseException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository repository;
    private final CategoryService categoryService;
    private final ProductMapper mapper;

    @Override
    public Long createProduct(ProductRequest request) {

        Category category = categoryService.findById(request.categoryId());

        Product product = new Product(
                request.name(),
                request.description(),
                request.availableQuantity(),
                request.price(),
                category
        );

        Product saved = repository.save(product);
        return saved.getId();
    }

    @Override
    public void updateProduct(Long id, ProductRequest request) {

        Product product = findById(id);
        Category category = categoryService.findById(request.categoryId());

        product.setName(request.name());
        product.setDescription(request.description());
        product.setAvailableQuantity(request.availableQuantity());
        product.setPrice(request.price());
        product.setCategory(category);
        repository.save(product);

    }

    @Override
    public void deleteProduct(Long id) {
        Product product = findById(id);
        repository.delete(product);
    }

    @Override
    public Product findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException("Product not found with ID: " + id));
    }

    @Override
    @Transactional(rollbackFor = ProductPurchaseException.class)
    public List<ProductPurchaseResponse> purchaseProducts(
            List<ProductPurchaseRequest> request
    ) {
        var productIds = request
                .stream()
                .map(ProductPurchaseRequest::productId)
                .toList();
        var storedProducts = repository.findAllByIdInOrderById(productIds);
        if (productIds.size() != storedProducts.size()) {
            throw new ProductPurchaseException("One or more products does not exist");
        }
        var sortedRequest = request
                .stream()
                .sorted(Comparator.comparing(ProductPurchaseRequest::productId))
                .toList();
        var purchasedProducts = new ArrayList<ProductPurchaseResponse>();
        for (int i = 0; i < storedProducts.size(); i++) {
            var product = storedProducts.get(i);
            var productRequest = sortedRequest.get(i);
            if (product.getAvailableQuantity() < productRequest.quantity()) {
                throw new ProductPurchaseException("Insufficient stock quantity for product with ID:: " + productRequest.productId());
            }
            var newAvailableQuantity = product.getAvailableQuantity() - productRequest.quantity();
            product.setAvailableQuantity(newAvailableQuantity);
            repository.save(product);
            purchasedProducts.add(mapper.toproductPurchaseResponse(product, productRequest.quantity()));
        }
        return purchasedProducts;
    }

    @Override
    public ProductResponse getProductById(Long id) {
        Product product = findById(id);
        return mapper.toResponse(product);
    }

    @Override
    public List<ProductResponse> getAllProduct() {
        return repository.findAll().stream()
                .map(mapper::toResponse)
                .toList();
    }

}
