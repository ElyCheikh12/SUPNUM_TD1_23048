package com.td1.demo.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.td1.demo.models.Serveur;
import com.td1.demo.reposotory.ServeurRepo;

@Service
public class ServeurService {

    @Autowired
    private ServeurRepo serveurRepo;
    public ResponseEntity<?> creeservice(Serveur srv) {
        serveurRepo.save(srv);
        return ResponseEntity.ok("Serveur created successfully");
        
    }
    public List<Serveur> getAllServeurs() {
        return serveurRepo.findAll();
    }
    public ResponseEntity<?> renommerserveur(Long id, String name ) {
        Serveur existingServeur = serveurRepo.findById(id).orElse(null);
        if (existingServeur != null) {
            existingServeur.setName(name);
            serveurRepo.save(existingServeur);
        }
        return ResponseEntity.ok("Serveur renamed successfully");
    }
    public ResponseEntity<String> getStatusserveur(Long id) {
        Serveur existingServeur = serveurRepo.findById(id).orElse(null);
        if (existingServeur != null) {
            boolean status = existingServeur.isStatus();
            return ResponseEntity.ok(String.valueOf(status));
        }
        return ResponseEntity.badRequest().body("Serveur not found");
    }
    public ResponseEntity<?> demarerServeur(Long id) {
        Serveur existingServeur = serveurRepo.findById(id).orElse(null);
        if (existingServeur != null) {
            existingServeur.setStatus(true);
            serveurRepo.save(existingServeur);
        }
        return ResponseEntity.ok("Serveur started successfully");
    }
    public ResponseEntity<?> arreterServeur(Long id) {
        Serveur existingServeur = serveurRepo.findById(id).orElse(null);
        if (existingServeur != null) {
            existingServeur.setStatus(false);
            serveurRepo.save(existingServeur);
        }
        return ResponseEntity.ok("Serveur stopped successfully");
    }
    public ResponseEntity<?> deleteServeur(Long id) {
        Serveur existingServeur = serveurRepo.findById(id).orElse(null);
        if (existingServeur != null) {
            if (existingServeur.isStatus()) {
                return ResponseEntity.badRequest().body("Cannot delete a running serveur");
            }
            serveurRepo.delete(existingServeur);
            return ResponseEntity.ok("Serveur deleted successfully");
        }
        return ResponseEntity.badRequest().body("Serveur not found");
    }
}
