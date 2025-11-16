package com.td1.demo.SOAP;


import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;

import com.td1.demo.models.Serveur;
import com.td1.demo.reposotory.ServeurRepo;
import com.td1.demo.services.ServeurService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;

import java.util.List;

@Endpoint
public class serveurControllerEndpoint {

    private static final String NAMESPACE_URI = "http://td1.com/serveur";

    @Autowired
    private ServeurRepo serveurRepo;

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "creeserviceRequest")
    @ResponsePayload
    public Serveur creeservice(@RequestPayload Serveur request) {
        serveurRepo.save(request);
        return request;
        
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "listerServeurRequest")
    @ResponsePayload
    public List<Serveur> listerServeur() {
        List<Serveur> liste = serveurRepo.findAll();
       
        return liste;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "renommerserveurRequest")
    @ResponsePayload
   public ResponseEntity<?> renommerserveur(Long id, String name ) {
        Serveur existingServeur = serveurRepo.findById(id).orElse(null);
        if (existingServeur != null) {
            existingServeur.setName(name);
            serveurRepo.save(existingServeur);
        }
        return ResponseEntity.ok("Serveur renamed successfully");
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "getStatusserveurRequest")
    @ResponsePayload
     public ResponseEntity<String> getStatusserveur(Long id) {
        Serveur existingServeur = serveurRepo.findById(id).orElse(null);
        if (existingServeur != null) {
            boolean status = existingServeur.isStatus();
            return ResponseEntity.ok(String.valueOf(status));
        }
        return ResponseEntity.badRequest().body("Serveur not found");
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "demarerServeurRequest")
    @ResponsePayload
   public ResponseEntity<?> demarerServeur(Long id) {
        Serveur existingServeur = serveurRepo.findById(id).orElse(null);
        if (existingServeur != null) {
            existingServeur.setStatus(true);
            serveurRepo.save(existingServeur);
        }
        return ResponseEntity.ok("Serveur started successfully");
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "arreterServeurRequest")
    @ResponsePayload
     public ResponseEntity<?> arreterServeur(Long id) {
        Serveur existingServeur = serveurRepo.findById(id).orElse(null);
        if (existingServeur != null) {
            existingServeur.setStatus(false);
            serveurRepo.save(existingServeur);
        }
        return ResponseEntity.ok("Serveur stopped successfully");
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "deleteServeurRequest")
    @ResponsePayload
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
