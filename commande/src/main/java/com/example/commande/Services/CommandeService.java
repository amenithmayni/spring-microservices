package com.example.commande.Services;

import com.example.commande.Entity.Commande;
import com.example.commande.Repository.CommandeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CommandeService {
    private final CommandeRepository commandeRepository;

        public CommandeService(CommandeRepository commandeRepository) {
            this.commandeRepository = commandeRepository;
        }

        public List<Commande> getAll() {
            return commandeRepository.findAll();
        }

        public Commande getOne(Long id) {
            return commandeRepository.findById(id).orElse(null);
        }

        public Commande save(Commande commande) {
            return commandeRepository.save(commande);
        }
    }

