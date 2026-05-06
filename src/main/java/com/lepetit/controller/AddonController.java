package com.lepetit.controller;

import com.lepetit.model.Addon;
import com.lepetit.service.AddonService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/addons")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class AddonController {
    private final AddonService svc;

    @GetMapping              public List<Addon> getAll()                         { return svc.getAll(); }
    @GetMapping("/{type}")   public List<Addon> getByType(@PathVariable String type) { return svc.getByType(type); }
}
