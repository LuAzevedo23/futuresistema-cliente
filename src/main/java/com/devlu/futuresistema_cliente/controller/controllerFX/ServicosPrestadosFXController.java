package com.devlu.futuresistema_cliente.controller.controllerFX;

import com.devlu.futuresistema_cliente.controller.dto.ClienteDTO;
import com.devlu.futuresistema_cliente.controller.dto.ServicosPrestadosDTO;
import com.devlu.futuresistema_cliente.entities.FormaPagamento;
import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import java.math.BigDecimal;
import java.util.Arrays;

import com.devlu.futuresistema_cliente.business.ServicosPrestadosService;
import com.devlu.futuresistema_cliente.utils.Notificacao;
import javafx.stage.Stage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/**
 * Controller responsável pela interface de cadastro de serviços prestados.
 */
@Component
public class ServicosPrestadosFXController {

    @FXML
    private DatePicker dataServicoPicker;
    @FXML
    private TextField txtServico;
    @FXML
    private TextArea txtObservacoes;
    @FXML
    private TextField txtValorCobrado;
    @FXML
    private Label lblClienteNome;
    @FXML
    private ComboBox<String> comboFormaPagamento;


    @Autowired
    private ServicosPrestadosService servicoService;

    private ClienteDTO cliente;

    public void setCliente(ClienteDTO cliente) {
        this.cliente = cliente;
        if (lblClienteNome != null && cliente != null) {
            lblClienteNome.setText("Cliente: " + cliente.getNome());
        }
    }

    @FXML
    private void initialize() {

        // Ajusta tamanho da janela
        Platform.runLater(() -> {
            Stage stage = (Stage) txtServico.getScene().getWindow();
            stage.setWidth(500);   // largura desejada
            stage.setHeight(350);  // altura desejada
            stage.setMinWidth(500);  // opcional, evita encolher
            stage.setMinHeight(350); // opcional, evita encolher
        });

        // Preenche combo com opções
        comboFormaPagamento.setItems(
                FXCollections.observableArrayList(
                        Arrays.stream(FormaPagamento.values())
                                .map(FormaPagamento::getDescricao)
                                .toList()
                )
        );

        // Atualiza o nome do cliente, se já definido
        if (cliente != null && lblClienteNome != null) {
            lblClienteNome.setText("Cliente: " + cliente.getNome());
        }
    }

    @FXML
    private void salvarServico() {
        if (!validarCampos()) return; // Verifica se os campos foram preenchidos corretamente

        try {
            // Cria um DTO com os dados da tela
            ServicosPrestadosDTO dto = new ServicosPrestadosDTO();
            dto.setDataServico(dataServicoPicker.getValue());
            dto.setServicoRealizado(txtServico.getText().trim());
            dto.setObservacoes(txtObservacoes.getText().trim());

            // Trata valor com vírgula para ponto
            dto.setValorCobrado(new BigDecimal(txtValorCobrado.getText().replace(",", ".")));

            // Define o cliente (presumivelmente já atribuído anteriormente)
            dto.setCliente(cliente);

            dto.setFormaPagamento(comboFormaPagamento.getValue());

            // Chama o serviço que salva usando o DTO
            servicoService.save(dto);

            // Notifica sucesso
            Notificacao.exibirMensagem("Sucesso", "Serviço Cadastrado",
                    "O serviço foi salvo com sucesso.", Alert.AlertType.INFORMATION);

            // Fecha a janela atual
            fecharJanela();

        } catch (Exception e) {
            // Em caso de erro, exibe notificação
            Notificacao.exibirMensagem("Erro", "Erro ao Salvar Serviço",
                    "Ocorreu um erro ao salvar o serviço: " + e.getMessage(), Alert.AlertType.ERROR);
            e.printStackTrace();
        }
    }

    private boolean validarCampos() {
        StringBuilder erros = new StringBuilder();

        if (dataServicoPicker.getValue() == null) {
            erros.append("Data do serviço é obrigatória.\n");
        }
        if (txtServico.getText() == null || txtServico.getText().isBlank()) {
            erros.append("Descrição do serviço é obrigatória.\n");
        }
        if (txtValorCobrado.getText() == null || txtValorCobrado.getText().isBlank()) {
            erros.append("Valor cobrado é obrigatório.\n");
        } else {
            try {
                new BigDecimal(txtValorCobrado.getText().replace(",", "."));
            } catch (NumberFormatException e) {
                erros.append("Valor cobrado deve ser numérico.\n");
            }
        }

        if (erros.length() > 0) {
            Notificacao.exibirMensagem("Validação", "Campos obrigatórios",
                    erros.toString(), Alert.AlertType.WARNING);
            return false;
        }

        return true;
    }

    @FXML
    private void fecharJanela() {
        Stage stage = (Stage) txtServico.getScene().getWindow();
        stage.close();
    }
}
