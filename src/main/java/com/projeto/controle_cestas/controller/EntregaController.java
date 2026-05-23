package com.projeto.controle_cestas.controller;

import com.projeto.controle_cestas.model.Entrega;
import com.projeto.controle_cestas.repository.BeneficiarioRepository;
import com.projeto.controle_cestas.repository.EntregaRepository;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class EntregaController {

    private final EntregaRepository entregaRepository;
    private final BeneficiarioRepository beneficiarioRepository;

    public EntregaController(
            EntregaRepository entregaRepository,
            BeneficiarioRepository beneficiarioRepository
    ) {
        this.entregaRepository = entregaRepository;
        this.beneficiarioRepository = beneficiarioRepository;
    }

    @GetMapping("/entregas")
    public String listar(Model model) {

        model.addAttribute(
                "listaEntregas",
                entregaRepository.findAll()
        );

        return "entregas";
    }

    @GetMapping("/nova-entrega")
    public String novaEntrega(Model model) {

        model.addAttribute("entrega", new Entrega());

        model.addAttribute(
                "beneficiarios",
                beneficiarioRepository.findAll()
        );

        return "form-entrega";
    }

    @PostMapping("/salvar-entrega")
    public String salvarEntrega(Entrega entrega) {

        entregaRepository.save(entrega);

        return "redirect:/entregas";
    }
}