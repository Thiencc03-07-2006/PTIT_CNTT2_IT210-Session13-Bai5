package com.example.bai5.service;
import com.example.bai5.model.Prescription;
import com.example.bai5.repository.PrescriptionRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
public class PrescriptionService{

    @Autowired
    private PrescriptionRepository repository;

    public List<Prescription> getAll() {
        return repository.findAll();
    }

    public void save(Prescription prescription) {
        repository.save(prescription);
    }


    public List<Prescription> search(String code) {
        return repository.findByPatientCode(code);
    }
}