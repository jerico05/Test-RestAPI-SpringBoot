package com.autourducode.test_restapi.controller;

import com.autourducode.test_restapi.modele.Produit;
import com.autourducode.test_restapi.service.ProduitService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/produit")
@AllArgsConstructor
public class ProduitController {
    private final ProduitService produitService;

    @PostMapping("/create")
    public Produit create(@RequestBody Produit produit){
        return produitService.ajouter(produit);
    }
    @GetMapping("/list")
    public List<Produit> read(){
        return produitService.lister();
    }
    @PutMapping("/modifier")
    public Produit update(@RequestBody Produit produit, @PathVariable Long id){
        return produitService.modifier(produit, id);
    }

    @DeleteMapping("/supprimer/{id}")
    public String delete(@PathVariable Long id){
        produitService.supprimer(id);
        return "Produit supprimé";
    }


}
