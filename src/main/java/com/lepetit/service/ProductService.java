package com.lepetit.service;

import com.lepetit.model.Product;
import com.lepetit.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {
    private final ProductRepository repo;

    public List<Product> getAll()          { return repo.findAll(); }
    public List<Product> getAvailable()    { return repo.findByAvailableTrue(); }
    public Product getById(Long id)        { return repo.findById(id).orElseThrow(); }
    public List<Product> getByCategory(Long catId) { return repo.findByCategoryId(catId); }
    public Product save(Product p)         { return repo.save(p); }
    public void delete(Long id)            { repo.deleteById(id); }
}
