package az.tarkhangurbanli.ecommerce.product;


import java.util.List;

public interface ProductService {
    Long createProduct(ProductRequest request);

    void updateProduct(Long id, ProductRequest request);

    void deleteProduct(Long id);

    List<ProductPurchaseResponse> purchaseProducts(List<ProductPurchaseRequest> request);

    Product findById(Long id);

    ProductResponse getProductById(Long id);

    List<ProductResponse> getAllProduct();
}
