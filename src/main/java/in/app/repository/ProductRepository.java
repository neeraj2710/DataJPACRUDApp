package in.app.repository;


import in.app.model.Product;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@Transactional
public class ProductRepository {

    @PersistenceContext
    private EntityManager manager;

    public void save(Product p ){
        manager.persist(p);
    }

    public Product getById(int id){
        return manager.find(Product.class, id);
    }

    public Product update(Product p){
        return manager.merge(p);
    }

    public void remove(int id){
        Product p = getById(id);
        if(p!=null) manager.remove(p);
    }

    public List<Product> getAllProducts(){
        String sql = "FROM Product";
        TypedQuery<Product> query = manager.createQuery(sql, Product.class);
        return query.getResultList();
    }

    public Product findByName(String name){
        String sql = "FROM Product p WHERE LOWER(p.name) = LOWER(:name)";
        TypedQuery<Product> query = manager.createQuery(sql, Product.class);
        query.setParameter("name", name);
        return query.getSingleResult();
    }

    public List<Product> findByPriceRange(int low, int high){
        String jpql = "FROM Product p WHERE p.price >= :low AND p.price <= :high";
        TypedQuery<Product> query = manager.createQuery(jpql, Product.class);
        query.setParameter("low",low);
        query.setParameter("high",high);
        return query.getResultList();
    }

    public List<Product> getBelowThreshold(){
        String jpql = "FROM Product p WHERE p.quantity < 12";
        TypedQuery<Product> query = manager.createQuery(jpql, Product.class);
        return query.getResultList();
    }

    public List<Product> search(String key){
        String jpql = "FROM Product p WHERE LOWER(p.name) LIKE LOWER(CONCAT('%',:key,'%')) ";
        TypedQuery<Product> query = manager.createQuery(jpql, Product.class);
        query.setParameter("key",key);
        return query.getResultList();
    }

}
