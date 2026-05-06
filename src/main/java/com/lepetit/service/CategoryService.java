package com.lepetit.service;

import com.lepetit.model.Category;
import com.lepetit.repository.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryService {
    private final CategoryRepository repo;

    public List<Category> getAll()    { return repo.findAll(); }
    public Category getById(Long id)  { return repo.findById(id).orElseThrow(); }
    public Category save(Category c)  { return repo.save(c); }
    public void delete(Long id)       { repo.deleteById(id); }
}
