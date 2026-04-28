package warehouse.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import warehouse.model.ProductData;

public interface ProductRepository extends MongoRepository<ProductData, String> {
}
