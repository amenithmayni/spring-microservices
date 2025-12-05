package com.example.livreur.Service;

import com.example.livreur.Entity.Livreur;
import com.example.livreur.Repository.LivreurRepository;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class LivreurService {
    private final LivreurRepository livreurRepository;

    public LivreurService(LivreurRepository livreurRepository) {
        this.livreurRepository = livreurRepository;
    }

    public List<Livreur> getAll() {
        return livreurRepository.findAll();
    }

    public Livreur getOne(Long id) {
        return livreurRepository.findById(id).orElse(null);
    }

    public Livreur save(Livreur livreur) {
        return livreurRepository.save(livreur);
    }
}
