package com.projeto.controle_cestas.repository;

import com.projeto.controle_cestas.model.Beneficiario;
import org.springframework.data.jpa.repository.JpaRepository;
import jakarta.validation.Valid;
import org.springframework.validation.BindingResult;

public interface BeneficiarioRepository extends JpaRepository<Beneficiario, Long> {

}