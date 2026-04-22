package com.example.bai5.repository;

import com.example.bai5.model.Prescription;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
@Transactional
public class PrescriptionRepository {

    @Autowired
    private SessionFactory sessionFactory;

    public List<Prescription> findAll() {
        return sessionFactory.getCurrentSession()
                .createQuery("from Prescription", Prescription.class)
                .list();
    }

    public void save(Prescription prescription) {
        sessionFactory.getCurrentSession().persist(prescription);
    }



    public List<Prescription> findByPatientCode(String code) {
        return sessionFactory.getCurrentSession()
                .createQuery("from Prescription p where p.patient.code = :code", Prescription.class)
                .setParameter("code", code)
                .list();
    }
}