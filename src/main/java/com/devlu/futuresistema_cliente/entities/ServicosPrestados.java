package com.devlu.futuresistema_cliente.entities;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "tb_servicos_prestados")
public class ServicosPrestados {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate dataServico;
    private String servicoRealizado;
    private String observacoes;
    private BigDecimal valorCobrado;

    // Relacionamento Many-to-One com Cliente
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "cliente_id")
    private Cliente cliente;

    @Enumerated(EnumType.STRING) // salva como "DINHEIRO", "PIX", etc. no banco
    @Column(nullable = false)
    private FormaPagamento formaPagamento;

    public ServicosPrestados() {}

    public ServicosPrestados(Long id, LocalDate dataServico, String servicoRealizado, String observacoes,
                             BigDecimal valorCobrado, Cliente cliente, FormaPagamento formaPagamento) {
        this.id = id;
        this.dataServico = dataServico;
        this.servicoRealizado = servicoRealizado;
        this.observacoes = observacoes;
        this.valorCobrado = valorCobrado;
        this.cliente = cliente;
        this.formaPagamento = formaPagamento;
    }

    // Getters e setters

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public LocalDate getDataServico() { return dataServico; }
    public void setDataServico(LocalDate dataServico) { this.dataServico = dataServico; }

    public String getServicoRealizado() { return servicoRealizado; }
    public void setServicoRealizado(String servicoRealizado) { this.servicoRealizado = servicoRealizado; }

    public String getObservacoes() { return observacoes; }
    public void setObservacoes(String observacoes) { this.observacoes = observacoes; }

    public BigDecimal getValorCobrado() { return valorCobrado; }
    public void setValorCobrado(BigDecimal valorCobrado) { this.valorCobrado = valorCobrado; }

    public Cliente getCliente() { return cliente; }
    public void setCliente(Cliente cliente) { this.cliente = cliente; }

    public FormaPagamento getFormaPagamento() { return formaPagamento; }
    public void setFormaPagamento(FormaPagamento formaPagamento) { this.formaPagamento = formaPagamento; }
}
