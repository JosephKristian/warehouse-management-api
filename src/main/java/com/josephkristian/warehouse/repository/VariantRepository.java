package com.josephkristian.warehouse.repository;

import com.josephkristian.warehouse.model.Variant;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VariantRepository extends JpaRepository<Variant, Long> {
}