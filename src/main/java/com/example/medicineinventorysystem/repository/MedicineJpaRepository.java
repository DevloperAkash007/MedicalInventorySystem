package com.example.medicineinventorysystem.repository;

import com.example.medicineinventorysystem.model.Medicine;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MedicineJpaRepository extends JpaRepository<Medicine, Long> {
}
