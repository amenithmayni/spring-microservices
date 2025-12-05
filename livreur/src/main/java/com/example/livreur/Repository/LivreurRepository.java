package com.example.livreur.Repository;

import com.example.livreur.Entity.Livreur;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LivreurRepository extends JpaRepository <Livreur, Long> {
}
