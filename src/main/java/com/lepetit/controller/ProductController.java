package com.lepetit.controller;

import com.lepetit.model.Product;
import com.lepetit.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/products")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class ProductController {
    private final ProductService svc;

    @GetMapping                        public List<Product> getAll()                                          { return svc.getAvailable(); }
    @GetMapping("/{id}")               public ResponseEntity<Product> getById(@PathVariable Long id)          { return ResponseEntity.ok(svc.getById(id)); }
    @GetMapping("/category/{catId}")   public List<Product> getByCategory(@PathVariable Long catId)           { return svc.getByCategory(catId); }
    @PostMapping                       public ResponseEntity<Product> create(@RequestBody Product p)           { return ResponseEntity.ok(svc.save(p)); }
    @PutMapping("/{id}")               public ResponseEntity<Product> update(@PathVariable Long id, @RequestBody Product p) { p.setId(id); return ResponseEntity.ok(svc.save(p)); }
    @DeleteMapping("/{id}")            public ResponseEntity<Void> delete(@PathVariable Long id)              { svc.delete(id); return ResponseEntity.noContent().build(); }
}
