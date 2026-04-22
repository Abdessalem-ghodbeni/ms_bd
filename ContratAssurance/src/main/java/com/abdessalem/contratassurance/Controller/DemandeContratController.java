package com.abdessalem.contratassurance.Controller;

import com.abdessalem.contratassurance.Entity.DemandeContrat;
import com.abdessalem.contratassurance.Services.IServices.IDemandeContratService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/demandes")
public class DemandeContratController {
    private final IDemandeContratService service_demande;
    @PostMapping(path = "add")
    public ResponseEntity<?> ajouterDemande(@RequestBody DemandeContrat demande) {
        try {

            return new ResponseEntity<>(service_demande.ajouterDemande(demande), HttpStatus.CREATED);
        } catch (Exception exception) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(exception.getMessage());
        }
    }


    @GetMapping(path = "liste")
//    public List<DemandeContrat> getAllDemandes() {
//        return service_demande.getAllDemandes();
//    }
    public ResponseEntity<?> liste() {
        try {

            return  ResponseEntity.ok(service_demande.getAllDemandes());
        } catch (Exception exception) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(exception.getMessage());
        }
    }

}
