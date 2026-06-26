package com.autourducode.test_restapi.service;

import com.autourducode.test_restapi.modele.Produit;
import com.autourducode.test_restapi.repository.ProduitRepository;
import lombok.AllArgsConstructor;
import org.springframework.data.repository.core.support.RepositoryMethodInvocationListener;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class ProduitServiceImpl implements ProduitService{

    private final ProduitRepository produitRepository;

    @Override
    public Produit ajouter(Produit produit) {
        return produitRepository.save(produit);
    }

    @Override
    public List<Produit> lister() {
        return produitRepository.findAll();
    }

    @Override
    public Produit modifier(Produit produit, Long id) {
        return produitRepository.findById(id)
                .map(p ->{
                    p.setNom(p.getNom());
                    p.setDescription(p.getDescription());
                    p.setPrix(p.getPrix());
                    return produitRepository.save(p);
                }).orElseThrow(() -> new RuntimeException("Produit non trouvé"));
    }

    @Override
    public String supprimer(Long id) {
        produitRepository.deleteById(id);
        return "Produit supprimé";
    }
}
