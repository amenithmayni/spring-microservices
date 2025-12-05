package com.example.livreur.Controller;

import com.example.livreur.Entity.Livreur;
import com.example.livreur.Service.LivreurService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/livreurs")
public class LivreurController {
    private final LivreurService livreurService;

    public LivreurController(LivreurService livreurService) {
        this.livreurService = livreurService;
    }

    @GetMapping
    public List<Livreur> getAll() {
        return livreurService.getAll();
    }

    @GetMapping("/{id}")
    public Livreur getOne(@PathVariable Long id) {
        return livreurService.getOne(id);
    }

    @PostMapping
    public Livreur save(@RequestBody Livreur livreur) {
        return livreurService.save(livreur);
    }
}
