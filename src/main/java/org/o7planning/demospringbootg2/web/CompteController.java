package org.o7planning.demospringbootg2.web;

import org.o7planning.demospringbootg2.entities.Compte;
import org.o7planning.demospringbootg2.repositories.ClientRepository;
import org.o7planning.demospringbootg2.repositories.CompteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.List;

@Controller
@RequestMapping("/comptes")
public class CompteController {

    @Autowired
    private CompteRepository compteRepository;

    @Autowired
    private ClientRepository clientRepository;

    @GetMapping
    public String listComptes(Model model) {
        List<Compte> comptes = compteRepository.findAll();
        model.addAttribute("comptes", comptes);
        return "comptes";
    }

    @GetMapping("/new")
    public String newCompteForm(Model model) {
        model.addAttribute("compte", new Compte());
        model.addAttribute("clients", clientRepository.findAll());
        return "formCompte";
    }

    @PostMapping("/save")
    public String saveCompte(Compte compte) {
        compte.setDateCreation(new Date());
        compteRepository.save(compte);
        return "redirect:/comptes";
    }

    @GetMapping("/delete/{id}")
    public String deleteCompte(@PathVariable String id) {
        compteRepository.deleteById(id);
        return "redirect:/comptes";
    }
}
