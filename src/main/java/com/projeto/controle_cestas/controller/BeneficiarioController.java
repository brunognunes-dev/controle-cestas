package com.projeto.controle_cestas.controller;

import org.springframework.web.bind.annotation.PathVariable;
import com.projeto.controle_cestas.model.Beneficiario;
import com.projeto.controle_cestas.repository.BeneficiarioRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import jakarta.validation.Valid;
import org.springframework.validation.BindingResult;

@Controller
public class BeneficiarioController {

    private final BeneficiarioRepository repository;

    public BeneficiarioController(BeneficiarioRepository repository) {
        this.repository = repository;
    }

    @GetMapping("/beneficiarios")
    public String listar(Model model) {

        model.addAttribute("lista", repository.findAll());

        return "lista";
    }

    @GetMapping("/novo")
    public String novo(Model model) {

        model.addAttribute("beneficiario", new Beneficiario());

        return "formulario";
    }

    @GetMapping("/editar/{id}")
    public String editar(
            @PathVariable Long id,
            Model model
    ) {

        Beneficiario beneficiario = repository
                .findById(id)
                .orElseThrow();

        model.addAttribute(
                "beneficiario",
                beneficiario
        );

        return "formulario";
    }

    @GetMapping("/excluir/{id}")
    public String excluir(@PathVariable Long id) {

        repository.deleteById(id);

        return "redirect:/";
    }

    @PostMapping("/salvar")
    public String salvar(
            @Valid Beneficiario beneficiario,
            BindingResult result
    ) {
        if (result.hasErrors()) {
            return "formulario";
        }

        repository.save(beneficiario);

        return "redirect:/";
    }
}