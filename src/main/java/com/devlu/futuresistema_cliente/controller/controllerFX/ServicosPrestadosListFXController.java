package com.devlu.futuresistema_cliente.controller.controllerFX;

import com.devlu.futuresistema_cliente.business.ServicosPrestadosService;
import com.devlu.futuresistema_cliente.controller.dto.ServicosPrestadosDTO;
import com.devlu.futuresistema_cliente.entities.FormaPagamento;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

@Component
public class ServicosPrestadosListFXController {

    @FXML private TableView<ServicosPrestadosDTO> tabelaServicos;
    @FXML private TableColumn<ServicosPrestadosDTO, String> colCliente;
    @FXML private TableColumn<ServicosPrestadosDTO, String> colDescricao;
    @FXML private TableColumn<ServicosPrestadosDTO, String> colObservacoes;
    @FXML private TableColumn<ServicosPrestadosDTO, BigDecimal> colValor;
    @FXML private TableColumn<ServicosPrestadosDTO, LocalDate> colData;
    @FXML private TableColumn<ServicosPrestadosDTO, String> colFormaPagamento;

    @Autowired
    private ServicosPrestadosService service;

    @FXML
    public void initialize() {
        colCliente.setCellValueFactory(cell -> {
            if (cell.getValue().getCliente() != null) {
                return new javafx.beans.property.SimpleStringProperty(cell.getValue().getCliente().getNome());
            } else {
                return new javafx.beans.property.SimpleStringProperty("");
            }
        });
        colDescricao.setCellValueFactory(cell -> new javafx.beans.property.SimpleStringProperty(cell.getValue().getServicoRealizado()));
        colObservacoes.setCellValueFactory(cell -> new javafx.beans.property.SimpleStringProperty(cell.getValue().getObservacoes()));
        colValor.setCellValueFactory(cell -> new javafx.beans.property.SimpleObjectProperty<>(cell.getValue().getValorCobrado()));
        colData.setCellValueFactory(cell -> new javafx.beans.property.SimpleObjectProperty<>(cell.getValue().getDataServico()));
        colFormaPagamento.setCellValueFactory(cell -> new javafx.beans.property.SimpleStringProperty(cell.getValue().getFormaPagamento()));

        List<ServicosPrestadosDTO> servicos = service.findAllDTOs();
        tabelaServicos.setItems(FXCollections.observableArrayList(servicos));
    }

    @FXML
    private void editarSelecionado() {
        ServicosPrestadosDTO servico = tabelaServicos.getSelectionModel().getSelectedItem();
        if (servico == null) {
            Alert alert = new Alert(Alert.AlertType.WARNING, "Selecione um serviço para editar!", ButtonType.OK);
            alert.showAndWait();
            return;
        }

        Dialog<ServicosPrestadosDTO> dialog = new Dialog<>();
        dialog.setTitle("Editar Serviço");
        ButtonType salvarButton = new ButtonType("Salvar", ButtonBar.ButtonData.OK_DONE);
        dialog.getDialogPane().getButtonTypes().addAll(salvarButton, ButtonType.CANCEL);

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(20, 150, 10, 10));

        TextField txtDescricao = new TextField(servico.getServicoRealizado());
        TextField txtValor = new TextField(servico.getValorCobrado().toString());
        DatePicker datePicker = new DatePicker(servico.getDataServico());

        ComboBox<FormaPagamento> comboPagamento = new ComboBox<>();
        comboPagamento.getItems().setAll(FormaPagamento.values());
        comboPagamento.setCellFactory(cb -> new ListCell<>() {
            @Override
            protected void updateItem(FormaPagamento item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty || item == null ? null : item.getDescricao());
            }
        });
        comboPagamento.setButtonCell(new ListCell<>() {
            @Override
            protected void updateItem(FormaPagamento item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty || item == null ? null : item.getDescricao());
            }
        });
        comboPagamento.setValue(Arrays.stream(FormaPagamento.values())
                .filter(fp -> fp.getDescricao().equals(servico.getFormaPagamento()))
                .findFirst()
                .orElse(null)
        );

        TextArea txtObservacoes = new TextArea(servico.getObservacoes());

        grid.add(new Label("Descrição:"), 0, 0); grid.add(txtDescricao, 1, 0);
        grid.add(new Label("Valor:"), 0, 1); grid.add(txtValor, 1, 1);
        grid.add(new Label("Data:"), 0, 2); grid.add(datePicker, 1, 2);
        grid.add(new Label("Forma de Pagamento:"), 0, 3); grid.add(comboPagamento, 1, 3);
        grid.add(new Label("Observações:"), 0, 4); grid.add(txtObservacoes, 1, 4);

        dialog.getDialogPane().setContent(grid);

        dialog.setResultConverter(dialogButton -> {
            if (dialogButton == salvarButton) {
                servico.setServicoRealizado(txtDescricao.getText());
                servico.setValorCobrado(new BigDecimal(txtValor.getText().replace(",", ".")));
                servico.setDataServico(datePicker.getValue());
                servico.setFormaPagamento(comboPagamento.getValue().getDescricao());
                servico.setObservacoes(txtObservacoes.getText());
                return servico;
            }
            return null;
        });

        dialog.showAndWait().ifPresent(updatedServico -> {
            service.update(updatedServico);
            tabelaServicos.refresh();
        });
    }
}
