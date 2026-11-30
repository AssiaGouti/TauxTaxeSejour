package com.example.taxesejour.ws;

import com.example.taxesejour.entity.CategorieTerrain;
import com.example.taxesejour.service.CategorieTerrainService;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;

import java.util.List;

@RestController
@RequestMapping("/api/categories-terrain")
public class CategorieTerrainWs {

    private final CategorieTerrainService service;

    public CategorieTerrainWs(CategorieTerrainService service) {
        this.service = service;
    }


    @PostMapping
    public CategorieTerrain save(@RequestBody CategorieTerrain c) {
        return service.save(c);
    }


    @GetMapping
    public List<CategorieTerrain> findAll() {
        return service.findAll();
    }


    @GetMapping("/{id}")
    public ResponseEntity<CategorieTerrain> findById(
            @PathVariable Long id) {

        return service.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }


    @PutMapping("/{id}")
    public ResponseEntity<CategorieTerrain> update(
            @PathVariable Long id,
            @RequestBody CategorieTerrain c) {

        if (!service.findById(id).isPresent()) {
            return ResponseEntity.notFound().build();
        }

        c.setId(id);
        CategorieTerrain result = service.save(c);

        return ResponseEntity.ok(result);
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {

        if (!service.findById(id).isPresent()) {
            return ResponseEntity.notFound().build();
        }

        service.delete(id);

        return ResponseEntity.noContent().build();
    }
}