package com.example.bai5.repository;

import com.example.bai5.model.Medicine;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
@Transactional
public class MedicineRepository {

    @Autowired
    private SessionFactory sessionFactory;

    public List<Medicine> findAll() {
        return sessionFactory.getCurrentSession()
                .createQuery("from Medicine", Medicine.class)
                .list();
    }
}