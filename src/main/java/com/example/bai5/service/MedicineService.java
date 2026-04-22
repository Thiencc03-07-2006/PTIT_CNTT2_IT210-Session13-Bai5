package com.example.bai5.service;

import com.example.bai5.model.Medicine;
import com.example.bai5.repository.MedicineRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class MedicineService {

    @Autowired
    private MedicineRepository repository;

    public List<Medicine> getAll() {
        return repository.findAll();
    }
}