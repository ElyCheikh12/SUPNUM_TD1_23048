package com.td1.demo.controllers;

import org.springframework.web.bind.annotation.RestController;

import com.td1.demo.models.Server;
import com.td1.demo.services.ServerService;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;



@RestController
public class serverController {

    @Autowired
    private ServerService serveurService;
    @PostMapping("/createServer")
    public ResponseEntity<?> creeservice(@RequestBody Server srv) {
        return serveurService.creeservice(srv);
    }

    @GetMapping("/listServers")
    public List<Server> getServeurs() {
        return serveurService.getAllServeurs();
    }

    @PutMapping("/renommerserveur/{id}")
    public ResponseEntity<?> renommerserveur(@PathVariable Long id, @RequestBody String name) {
        return serveurService.renommerserveur(id, name);
    }

     @GetMapping("/getStatusServer/{id}")
     public ResponseEntity<String> getStatusserveur(@PathVariable Long id) {
        return serveurService.getStatusserveur(id);
    }
    
    @GetMapping("/startServer/{id}")
     public ResponseEntity<?> demarerServeur(@PathVariable Long id) {
        return serveurService.demarerServeur(id);
    }
    @GetMapping("/stopServer/{id}")
     public ResponseEntity<?> arreterServeur(@PathVariable Long id) {
        return serveurService.arreterServeur(id);
    }

    @DeleteMapping("/deleteServer/{id}")
    public ResponseEntity<?> deleteServeur(@PathVariable Long id) {
        return serveurService.deleteServeur(id);
    }

}
