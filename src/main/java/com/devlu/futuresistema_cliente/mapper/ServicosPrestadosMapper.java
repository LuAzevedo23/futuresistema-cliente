package com.devlu.futuresistema_cliente.mapper;

import com.devlu.futuresistema_cliente.controller.dto.ClienteDTO;
import com.devlu.futuresistema_cliente.controller.dto.ServicosPrestadosDTO;
import com.devlu.futuresistema_cliente.entities.Cliente;
import com.devlu.futuresistema_cliente.entities.FormaPagamento;
import com.devlu.futuresistema_cliente.entities.ServicosPrestados;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Component
public class ServicosPrestadosMapper {

    public ServicosPrestados toEntity(ServicosPrestadosDTO dto) {
        if (dto == null) return null;

        ServicosPrestados entity = new ServicosPrestados();
        entity.setId(dto.getId()); // importante para atualização
        entity.setDataServico(dto.getDataServico());
        entity.setServicoRealizado(dto.getServicoRealizado());
        entity.setObservacoes(dto.getObservacoes());
        entity.setValorCobrado(dto.getValorCobrado());

        if (dto.getCliente() != null)
            entity.setCliente(new Cliente(dto.getCliente().getId()));

        if (dto.getFormaPagamento() != null)
            entity.setFormaPagamento(
                    Arrays.stream(FormaPagamento.values())
                            .filter(fp -> fp.getDescricao().equalsIgnoreCase(dto.getFormaPagamento()))
                            .findFirst()
                            .orElseThrow(() -> new IllegalArgumentException("Forma de pagamento inválida: " + dto.getFormaPagamento()))
            );

        return entity;
    }

    public ServicosPrestadosDTO toDTO(ServicosPrestados entity) {
        if (entity == null) return null;

        ServicosPrestadosDTO dto = new ServicosPrestadosDTO();
        dto.setId(entity.getId());
        dto.setDataServico(entity.getDataServico());
        dto.setServicoRealizado(entity.getServicoRealizado());
        dto.setObservacoes(entity.getObservacoes());
        dto.setValorCobrado(entity.getValorCobrado());

        if (entity.getCliente() != null) {
            ClienteDTO clienteDTO = new ClienteDTO();
            clienteDTO.setId(entity.getCliente().getId());
            clienteDTO.setNome(entity.getCliente().getNome());
            dto.setCliente(clienteDTO);
        }

        if (entity.getFormaPagamento() != null)
            dto.setFormaPagamento(entity.getFormaPagamento().getDescricao());

        return dto;
    }
}
