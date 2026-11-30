package com.example.tax.dao;

import com.example.tax.entity.Rue;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RueDao extends JpaRepository<Rue , Long> {

    Rue findByCode(String code);

    void deleteByCode(String code);
}
