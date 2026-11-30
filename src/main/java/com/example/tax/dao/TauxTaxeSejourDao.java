package com.example.tax.dao;

import com.example.tax.entity.TauxTaxeSejour;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TauxTaxeSejourDao
        extends JpaRepository<TauxTaxeSejour, Long> {

    TauxTaxeSejour findByReference(String reference);
}