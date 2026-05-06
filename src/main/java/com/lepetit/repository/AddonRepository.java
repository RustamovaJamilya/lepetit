package com.lepetit.repository;

import com.lepetit.model.Addon;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface AddonRepository extends JpaRepository<Addon, Long> {
    List<Addon> findByType(String type);
}
