package com.devlu.futuresistema_cliente.business;

import com.devlu.futuresistema_cliente.controller.dto.ServicosPrestadosDTO;
import com.devlu.futuresistema_cliente.entities.FormaPagamento;
import com.devlu.futuresistema_cliente.entities.ServicosPrestados;
import com.devlu.futuresistema_cliente.mapper.ServicosPrestadosMapper;
import com.devlu.futuresistema_cliente.repository.ServicosPrestadosRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ServicosPrestadosService {

    @Autowired
    private ServicosPrestadosRepository repository;

    @Autowired
    private ServicosPrestadosMapper mapper;

    public ServicosPrestadosService(ServicosPrestadosRepository repository) {
        this.repository = repository;
    }

    /*
    public ServicosPrestados save(ServicosPrestadosDTO dto) {
        ServicosPrestados entity = mapper.toEntity(dto);
        return repository.save(entity);
    }

     */

    public List<ServicosPrestados> findAll() {
        return repository.findAll();
    }

    public Optional<ServicosPrestados> findById(Long id) {
        return repository.findById(id);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }

    // NOVO método para buscar serviços por clienteId
    public List<ServicosPrestados> findByClienteId(Long clienteId) {
        return repository.findByClienteId(clienteId);
    }

    public List<ServicosPrestadosDTO> findAllDTOs() {
        return repository.findAll()
                .stream()
                .map(mapper::toDTO)
                .collect(Collectors.toList());
    }

    public ServicosPrestadosDTO save(ServicosPrestadosDTO dto) {
        ServicosPrestados entity;
        if (dto.getId() != null) {
            // Busca o registro existente
            entity = repository.findById(dto.getId())
                    .orElseThrow(() -> new RuntimeException("Serviço não encontrado"));
            // Atualiza os campos
            entity.setServicoRealizado(dto.getServicoRealizado());
            entity.setValorCobrado(dto.getValorCobrado());
            entity.setDataServico(dto.getDataServico());
            entity.setFormaPagamento(Arrays.stream(FormaPagamento.values())
                    .filter(fp -> fp.getDescricao().equalsIgnoreCase(dto.getFormaPagamento()))
                    .findFirst()
                    .orElseThrow());
        } else {
            // Cria novo
            entity = mapper.toEntity(dto);
        }

        entity = repository.save(entity);
        return mapper.toDTO(entity);
    }

    public ServicosPrestadosDTO update(ServicosPrestadosDTO dto) {
        if (dto.getId() == null) throw new IllegalArgumentException("Serviço sem ID");

        ServicosPrestados entity = repository.findById(dto.getId())
                .orElseThrow(() -> new IllegalArgumentException("Serviço não encontrado"));

        entity.setServicoRealizado(dto.getServicoRealizado());
        entity.setValorCobrado(dto.getValorCobrado());
        entity.setDataServico(dto.getDataServico());

        if (dto.getFormaPagamento() != null) {
            entity.setFormaPagamento(
                    Arrays.stream(FormaPagamento.values())
                            .filter(fp -> fp.getDescricao().equals(dto.getFormaPagamento()))
                            .findFirst()
                            .orElse(null)
            );
        }

        entity.setObservacoes(dto.getObservacoes());

        ServicosPrestados updated = repository.save(entity);
        return mapper.toDTO(updated);
    }

    // Renomeia este para deixar claro que retorna DTOs
    public List<ServicosPrestadosDTO> findDTOsByClienteId(Long clienteId) {
        return repository.findByClienteId(clienteId)
                .stream()
                .map(mapper::toDTO)
                .collect(Collectors.toList());
    }

}