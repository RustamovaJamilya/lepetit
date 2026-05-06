package com.lepetit.repository;

import com.lepetit.model.CustomerForm;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerFormRepository extends JpaRepository<CustomerForm, Long> {}
