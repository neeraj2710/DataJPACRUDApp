package in.app.services;

import in.app.model.Product;
import in.app.repository.ProductRepository;
import jakarta.persistence.TypedQuery;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    private ProductRepository repository;

    @Autowired
    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    public void save(Product p ){
        repository.save(p);
    }

    public Product getById(int id){
        return repository.getById(id);
    }

    public Product update(Product p){
        return repository.update(p);
    }

    public void remove(int id){
        repository.remove(id);
    }

    public List<Product> getAllProducts(){
        return repository.getAllProducts();
    }

    public Product findByName(String name){
        return repository.findByName(name);
    }

    public List<Product> findByPriceRange(int low, int high){
        return repository.findByPriceRange(low,high);
    }

    public List<Product> getBelowThreshold(){
        return repository.getBelowThreshold();
    }

    public List<Product> search(String key){
        return repository.search(key);
    }
}
