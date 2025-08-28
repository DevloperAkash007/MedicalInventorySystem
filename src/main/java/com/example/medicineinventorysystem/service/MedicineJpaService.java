package com.example.medicineinventorysystem.service;

import com.example.medicineinventorysystem.model.Medicine;
import com.example.medicineinventorysystem.repository.MedicineJpaRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MedicineJpaService {

    private MedicineJpaRepository repository;

    public void MedicineService(MedicineJpaRepository repository) {
        this.repository = repository;
    }

    public List<Medicine> getAllMedicines() {
        return repository.findAll();
    }

    public Optional<Medicine> getMedicineById(Long id) {
        return repository.findById(id);
    }

    public Medicine addMedicine(Medicine medicine) {
        return repository.save(medicine);
    }

    public Medicine updateMedicine(Long id, Medicine updatedMedicine) {
        return repository.findById(id)
                .map(medicine -> {
                    medicine.setName(updatedMedicine.getName());
                    medicine.setManufacturer(updatedMedicine.getManufacturer());
                    medicine.setQuantity(updatedMedicine.getQuantity());
                    medicine.setPrice(updatedMedicine.getPrice());
                    medicine.setExpiryDate(updatedMedicine.getExpiryDate());
                    return repository.save(medicine);
                })
                .orElseThrow(() -> new RuntimeException("Medicine not found"));
    }

    public void deleteMedicine(Long id) {
        repository.deleteById(id);
    }
}
