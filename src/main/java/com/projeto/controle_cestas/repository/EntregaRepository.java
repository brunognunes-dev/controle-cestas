package com.projeto.controle_cestas.repository;

import com.projeto.controle_cestas.model.Entrega;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface EntregaRepository extends JpaRepository<Entrega, Long> {
    @Query("SELECT SUM(e.quantidade) FROM Entrega e")
    Integer somarCestas();
}