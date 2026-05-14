package ar.edu.udeci.pv.restreactive;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
public class ProductServiceImpl implements ProductService{

    private final ProductRepository productRepository;

    @Autowired
    public ProductServiceImpl(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Override
    public Flux<Product> getAllProducts() {
        return productRepository.findAll();
    }

    @Override
    public Mono<Product> getProductById(Long id) {
        return productRepository.findById(id);
    }

    @Override
    public Mono<Product> saveProduct(Product product) {
        return productRepository.save(product);
    }

    @Override
    public Mono<Product> updateProduct(Long id, Product prod) {
        return productRepository.findById(id)
                .flatMap(existing -> {
                    existing.setName(prod.getName());
                    existing.setPrice(prod.getPrice());
                    existing.setStock(prod.getStock());
                    return productRepository.save(existing);
                });
    }

    @Override
    public Mono<Boolean> deleteProduct(Long id) {
        return productRepository.existsById(id)
                .flatMap(exists -> {
                    if (exists) {
                        return productRepository.deleteById(id)
                                .thenReturn(true);
                    } else {
                        return Mono.just(false);
                    }
                });
    }
}