package com.devlu.futuresistema_cliente.controller.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public class ServicosPrestadosDTO {

    private Long id;
    private LocalDate dataServico;
    private String servicoRealizado;
    private String observacoes;
    private BigDecimal valorCobrado;
    private ClienteDTO cliente;
    private String formaPagamento;


    public ServicosPrestadosDTO() {
    }

    // ✅ Construtor com todos os campos
    public ServicosPrestadosDTO(Long id, LocalDate dataServico, String servicoRealizado,
                                String observacoes, BigDecimal valorCobrado, ClienteDTO cliente) {
        this.id = id;
        this.dataServico = dataServico;
        this.servicoRealizado = servicoRealizado;
        this.observacoes = observacoes;
        this.valorCobrado = valorCobrado;
        this.cliente = cliente;
    }

    // Getters e Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDate getDataServico() {
        return dataServico;
    }

    public void setDataServico(LocalDate dataServico) {
        this.dataServico = dataServico;
    }

    public String getServicoRealizado() {
        return servicoRealizado;
    }

    public void setServicoRealizado(String servicoRealizado) {
        this.servicoRealizado = servicoRealizado;
    }

    public String getObservacoes() {
        return observacoes;
    }

    public void setObservacoes(String observacoes) {
        this.observacoes = observacoes;
    }

    public BigDecimal getValorCobrado() {
        return valorCobrado;
    }

    public void setValorCobrado(BigDecimal valorCobrado) {
        this.valorCobrado = valorCobrado;
    }

    public ClienteDTO getCliente() {
        return cliente;
    }

    public void setCliente(ClienteDTO cliente) {
        this.cliente = cliente;
    }

    public String getFormaPagamento() {
        return formaPagamento;
    }

    public void setFormaPagamento(String formaPagamento) {
        this.formaPagamento = formaPagamento;
    }

    public String getClienteNome() {
        return (cliente != null) ? cliente.getNome() : "";
    }

}
