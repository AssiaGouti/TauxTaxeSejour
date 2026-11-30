package com.example.tax.service;

import com.example.tax.dao.RueDao;
import com.example.tax.entity.Rue;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class RueService {

    private final RueDao rueDao;

    public RueService(RueDao rueDao) {
        this.rueDao = rueDao;
    }

    public Rue save(Rue rue) {
        return rueDao.save(rue);
    }

    public List<Rue> findAll() {
        return rueDao.findAll();
    }

    public Optional<Rue> findById(Long id) {
        return rueDao.findById(id);
    }

    public Rue update(Long id, Rue rue) {
        Rue existingRue = rueDao.findById(id)
                .orElseThrow(() -> new RuntimeException("Rue introuvable"));

        existingRue.setCode(rue.getCode());
        existingRue.setLibelle(rue.getLibelle());
        existingRue.setDescription(rue.getDescription());

        return rueDao.save(existingRue);
    }

    public void delete(Long id) {
        rueDao.deleteById(id);
    }

}
