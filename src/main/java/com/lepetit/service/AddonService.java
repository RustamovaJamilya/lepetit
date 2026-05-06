package com.lepetit.service;

import com.lepetit.model.Addon;
import com.lepetit.repository.AddonRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AddonService {
    private final AddonRepository repo;

    public List<Addon> getAll()           { return repo.findAll(); }
    public List<Addon> getByType(String t){ return repo.findByType(t); }
    public Addon save(Addon a)            { return repo.save(a); }
}
