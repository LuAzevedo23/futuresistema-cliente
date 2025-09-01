package com.devlu.futuresistema_cliente.repository;

import com.devlu.futuresistema_cliente.controller.dto.ServicosPrestadosDTO;
import com.devlu.futuresistema_cliente.entities.ServicosPrestados;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public interface ServicosPrestadosRepository extends JpaRepository<ServicosPrestados, Long> {

    @Query("SELECT new com.devlu.futuresistema_cliente.controller.dto.ServicosPrestadosDTO(" +
            "s.cliente.nome, s.servicoRealizado, s.valorCobrado, s.dataServico, s.formaPagamento) " +
            "FROM ServicosPrestados s")
    List<ServicosPrestadosDTO> findAllAsDTO();



    // Buscar serviços por ID do cliente
    List<ServicosPrestados> findByClienteId(Long clienteId);
}
