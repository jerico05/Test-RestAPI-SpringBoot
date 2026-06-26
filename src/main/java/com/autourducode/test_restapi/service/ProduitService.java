package com.autourducode.test_restapi.service;

import com.autourducode.test_restapi.modele.Produit;

import java.util.List;

public interface ProduitService {

    Produit ajouter(Produit produit);
    List<Produit> lister();
    Produit modifier(Produit produit, Long id);
    String supprimer(Long id);
}
