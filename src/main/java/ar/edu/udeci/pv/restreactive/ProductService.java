package ar.edu.udeci.pv.restreactive;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface ProductService {
    Flux<Product> getAllProducts();
    Mono<Product> getProductById(Long id);
    Mono<Product> saveProduct(Product product);
    Mono<Product> updateProduct(Long id, Product product);
    Mono<Boolean> deleteProduct(Long id);
}
