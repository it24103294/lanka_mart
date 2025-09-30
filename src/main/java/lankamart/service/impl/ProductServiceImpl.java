package lankamart.service.impl;

import lankamart.dto.ProductDto;
import lankamart.entity.Product;
import lankamart.repository.ProductRepository;
import lankamart.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProductServiceImpl implements ProductService {
    private final ProductRepository productRepository;

    @Autowired
    public ProductServiceImpl(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Override
    public void saveProduct(ProductDto productDto) { productRepository.save(convertToEntity(productDto)); }

    @Override
    public ProductDto getProductById(Long productId) { return productRepository.findById(productId).map(this::convertToDto).orElse(null); }

    @Override
    public List<ProductDto> getAllProducts() { return productRepository.findAll().stream().map(this::convertToDto).collect(Collectors.toList()); }

    @Override
    public List<ProductDto> searchProducts(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) { return getAllProducts(); }
        return productRepository.findByNameContainingIgnoreCase(keyword).stream().map(this::convertToDto).collect(Collectors.toList());
    }

    @Override
    public void deleteProduct(Long productId) { productRepository.deleteById(productId); }

    private ProductDto convertToDto(Product product) { return new ProductDto(product.getId(), product.getName(), product.getDescription(), product.getPrice(), product.getStockQuantity()); }

    private Product convertToEntity(ProductDto productDto) {
        Product product = new Product();
        product.setId(productDto.getId());
        product.setName(productDto.getName());
        product.setDescription(productDto.getDescription());
        product.setPrice(productDto.getPrice());
        product.setStockQuantity(productDto.getStockQuantity());
        return product;
    }
}
