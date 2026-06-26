package com.autourducode.test_restapi.repository;

import com.autourducode.test_restapi.modele.Produit;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProduitRepository extends JpaRepository<Produit, Long> {

    
}
