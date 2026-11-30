package com.example.taxesejour.service;

import com.example.taxesejour.dao.CategorieTerrainDao;
import com.example.taxesejour.entity.CategorieTerrain;

import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class CategorieTerrainService {

    private final CategorieTerrainDao dao;

    public CategorieTerrainService(CategorieTerrainDao dao) {
        this.dao = dao;
    }

    public List<CategorieTerrain> findAll() {
        return dao.findAll();
    }


    public Optional<CategorieTerrain> findById(Long id) {
        return dao.findById(id);
    }


    public CategorieTerrain save(CategorieTerrain c) {
        return dao.save(c);
    }


    public void delete(Long id) {
        dao.deleteById(id);
    }
}