
package com.example.autolocapi.web.controller;

import com.example.autolocapi.domain.Employe;
import com.example.autolocapi.service.EmployeAffectationService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/affectations/employes")
public class EmployeAffectationController {

    private final EmployeAffectationService service;

    public EmployeAffectationController(
            EmployeAffectationService service) {
        this.service = service;
    }

    @PutMapping("/{idEmploye}/desaffecter")
    public ResponseEntity<Employe> desaffecter(
            @PathVariable Long idEmploye) {

        return ResponseEntity.ok(
                service.desaffecterEmploye(idEmploye)
        );
    }

    @PutMapping("/{idEmploye}/affecter/{idAgence}")
    public ResponseEntity<Employe> affecter(
            @PathVariable Long idEmploye,
            @PathVariable Long idAgence) {

        return ResponseEntity.ok(
                service.affecterEmploye(
                        idEmploye, idAgence
                )
        );
    }
}
