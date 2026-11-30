package com.example.tax.ws;


import com.example.tax.entity.Rue;
import com.example.tax.service.RueService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/rue")
public class RueWs {
    private final RueService rueService;

    public RueWs(RueService rueService) {
        this.rueService = rueService;
    }

    @PostMapping
    public Rue save(@RequestBody Rue rue) {
        return rueService.save(rue);
    }

    @GetMapping
    public List<Rue> findAll() {
        return rueService.findAll();
    }

    @GetMapping("/{id}")
    public Optional<Rue> findById(@PathVariable Long id) {
        return rueService.findById(id);
    }

    @PutMapping("/{id}")
    public Rue update(@PathVariable Long id, @RequestBody Rue rue) {
        return rueService.update(id, rue);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        rueService.delete(id);
    }
}
