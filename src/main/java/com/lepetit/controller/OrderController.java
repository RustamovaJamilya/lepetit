package com.lepetit.controller;

import com.lepetit.model.Order;
import com.lepetit.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/orders")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class OrderController {
    private final OrderService svc;

    @GetMapping              public List<Order> getAll()                                                   { return svc.getAll(); }
    @GetMapping("/{id}")     public ResponseEntity<Order> getById(@PathVariable Long id)                   { return ResponseEntity.ok(svc.getById(id)); }
    @PostMapping             public ResponseEntity<Order> create(@RequestBody Order order)                  { return ResponseEntity.ok(svc.create(order)); }
    @PatchMapping("/{id}/status") public ResponseEntity<Order> updateStatus(
                                    @PathVariable Long id,
                                    @RequestParam Order.OrderStatus status)                                 { return ResponseEntity.ok(svc.updateStatus(id, status)); }
    @DeleteMapping("/{id}")  public ResponseEntity<Void> delete(@PathVariable Long id)                     { svc.delete(id); return ResponseEntity.noContent().build(); }
}
