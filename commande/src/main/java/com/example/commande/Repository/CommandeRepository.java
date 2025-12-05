package com.example.commande.Repository;

import com.example.commande.Entity.Commande;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CommandeRepository extends JpaRepository <Commande, Long> {
}
