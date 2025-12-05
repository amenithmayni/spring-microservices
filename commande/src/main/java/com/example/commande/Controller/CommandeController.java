package com.example.commande.Controller;

import com.example.commande.Entity.Commande;
import com.example.commande.Services.CommandeService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/commandes")
public class CommandeController {
    private final CommandeService commandeService;

        public CommandeController(CommandeService commandeService) {
            this.commandeService = commandeService;
        }

        @GetMapping
        public List<Commande> getAll() {
            return commandeService.getAll();
        }

        @GetMapping("/{id}")
        public Commande getOne(@PathVariable Long id) {
            return commandeService.getOne(id);
        }

        @PostMapping
        public Commande save(@RequestBody Commande commande) {
            return commandeService.save(commande);
        }
    }


