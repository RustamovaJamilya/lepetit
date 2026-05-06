package com.lepetit.controller;

import com.lepetit.model.Category;
import com.lepetit.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/categories")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class CategoryController {
    private final CategoryService svc;

    @GetMapping             public List<Category> getAll()                                         { return svc.getAll(); }
    @GetMapping("/{id}")    public ResponseEntity<Category> getById(@PathVariable Long id)         { return ResponseEntity.ok(svc.getById(id)); }
    @PostMapping            public ResponseEntity<Category> create(@RequestBody Category c)        { return ResponseEntity.ok(svc.save(c)); }
    @PutMapping("/{id}")    public ResponseEntity<Category> update(@PathVariable Long id, @RequestBody Category c) { c.setId(id); return ResponseEntity.ok(svc.save(c)); }
    @DeleteMapping("/{id}") public ResponseEntity<Void> delete(@PathVariable Long id)             { svc.delete(id); return ResponseEntity.noContent().build(); }
}
