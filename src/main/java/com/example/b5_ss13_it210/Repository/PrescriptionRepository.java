package com.example.b5_ss13_it210.Repository;

import com.example.b5_ss13_it210.entity.Prescription;
import jakarta.transaction.Transactional;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@Transactional
public class PrescriptionRepository {

    @Autowired
    private SessionFactory sessionFactory;

    public List<Prescription> findAll() {
        return sessionFactory.getCurrentSession()
                .createQuery("FROM Prescription", Prescription.class)
                .getResultList();
    }

    public void save(Prescription prescription) {
        sessionFactory.getCurrentSession().merge(prescription);
    }

    public List<Prescription> findByPatientCode(String code) {
        String hql = "FROM Prescription p WHERE p.patientCode LIKE :code";

        return sessionFactory.getCurrentSession()
                .createQuery(hql, Prescription.class)
                .setParameter("code", "%" + code + "%")
                .getResultList();
    }
}
