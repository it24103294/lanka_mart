package lankamart.service;

import lankamart.dto.ProductDto;
import java.util.List;

public interface ProductService {
    void saveProduct(ProductDto productDto);
    ProductDto getProductById(Long productId);
    List<ProductDto> getAllProducts();
    List<ProductDto> searchProducts(String keyword);
    void deleteProduct(Long productId);
}
