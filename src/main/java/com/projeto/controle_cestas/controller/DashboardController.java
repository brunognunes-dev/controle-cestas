package com.projeto.controle_cestas.controller;

import com.projeto.controle_cestas.repository.BeneficiarioRepository;
import com.projeto.controle_cestas.repository.EntregaRepository;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Controller;

import org.springframework.ui.Model;

import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DashboardController {

    @Autowired
    private BeneficiarioRepository beneficiarioRepository;

    @Autowired
    private EntregaRepository entregaRepository;

    @GetMapping("/")
    public String dashboard(Model model) {

        long totalBeneficiarios =
                beneficiarioRepository.count();

        long totalEntregas =
                entregaRepository.count();

        Integer totalCestas =
                entregaRepository.somarCestas();

        if (totalCestas == null) {
            totalCestas = 0;
        }

        model.addAttribute(
                "totalBeneficiarios",
                totalBeneficiarios
        );

        model.addAttribute(
                "totalEntregas",
                totalEntregas
        );

        model.addAttribute(
                "totalCestas",
                totalCestas
        );

        return "dashboard";
    }

}