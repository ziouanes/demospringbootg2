package org.o7planning.demospringbootg2.web;

import org.o7planning.demospringbootg2.entities.Compte;
import org.o7planning.demospringbootg2.entities.Operation;
import org.o7planning.demospringbootg2.repositories.CompteRepository;
import org.o7planning.demospringbootg2.repositories.OperationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.List;

@Controller
@RequestMapping("/operations")
public class OperationController {

    @Autowired
    private OperationRepository operationRepository;

    @Autowired
    private CompteRepository compteRepository;

    @GetMapping("/{numCompte}")
    public String listOperations(@PathVariable String numCompte, Model model) {
        Compte compte = compteRepository.findById(numCompte).orElse(null);
        model.addAttribute("compte", compte);
        if (compte != null) {
            model.addAttribute("operations", operationRepository.findByCompte(compte));
        }
        return "operations";
    }

    @PostMapping("/save")
    public String saveOperation(@RequestParam String numCompte,
                                @RequestParam String typeOperation,
                                @RequestParam double montant) {
        Compte compte = compteRepository.findById(numCompte).orElse(null);
        if (compte != null) {
            Operation operation = new Operation();
            operation.setDateOperation(new Date());
            operation.setTypeOperation(typeOperation);
            operation.setMontant(montant);
            operation.setCompte(compte);
            
            // Update account balance
            if ("VERSEMENT".equals(typeOperation)) {
                compte.setSolde(compte.getSolde() + montant);
                operationRepository.save(operation);
                compteRepository.save(compte);
            } else if ("RETRAIT".equals(typeOperation)) {
                if (compte.getSolde() >= montant) {
                    compte.setSolde(compte.getSolde() - montant);
                    operationRepository.save(operation);
                    compteRepository.save(compte);
                } else {
                    // Handle insufficient funds if needed
                    return "redirect:/operations/" + numCompte + "?error=insufficient_funds";
                }
            }
        }
        return "redirect:/operations/" + numCompte;
    }
}
