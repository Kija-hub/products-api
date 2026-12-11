package repository.java;

import org.springframework.stereotype.Repository;
import uk.ac.westminster.products_api.Product;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Repository
public class InMemoryProductRepository implements ProductRepository {

    private final Map<Long, Product> store = new
            HashMap<>();
    private Long nextId = 1L;



    @Override
    public List<Product> findAll() {
        return List.of();
    }

    @Override
    public Optional<Product> findById(Long id) {
        return Optional.empty();
    }

    @Override
    public Product save(Product product) {
        if (product.getId() == null) {
            product.setId(nextId);
            nextId += 1;
        }

        store.put(product.getId(),product);
        return product;
    }



    @Override
    public void delete(Long id) {

    }
}
