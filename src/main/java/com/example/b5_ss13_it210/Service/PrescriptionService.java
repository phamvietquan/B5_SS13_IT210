package com.example.b5_ss13_it210.Service;

import com.example.b5_ss13_it210.Repository.PrescriptionRepository;
import com.example.b5_ss13_it210.entity.Prescription;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
public class PrescriptionService {

    @Autowired
    private PrescriptionRepository repo;

    public List<Prescription> getAll() {
        return repo.findAll();
    }

    public void save(Prescription p) {
        repo.save(p);
    }

    public List<Prescription> search(String code) {
        return repo.findByPatientCode(code);
    }
}
