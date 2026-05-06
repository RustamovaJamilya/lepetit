package com.lepetit.controller;

import com.lepetit.model.CustomerForm;
import com.lepetit.service.RecommendationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/recommend")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class RecommendationController {
    private final RecommendationService svc;

    @PostMapping  public ResponseEntity<CustomerForm> recommend(@RequestBody CustomerForm form) { return ResponseEntity.ok(svc.recommend(form)); }
    @GetMapping   public List<CustomerForm> getAll()                                            { return svc.getAll(); }
}
