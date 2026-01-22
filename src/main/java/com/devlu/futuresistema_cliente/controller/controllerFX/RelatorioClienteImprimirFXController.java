package com.devlu.futuresistema_cliente.controller.controllerFX;

import com.devlu.futuresistema_cliente.business.ClienteService;
import com.devlu.futuresistema_cliente.business.ServicosPrestadosService;
import com.devlu.futuresistema_cliente.controller.controllerFX.callbacks.ClientManagementCallback;
import com.devlu.futuresistema_cliente.controller.dto.ClienteDTO;
import com.devlu.futuresistema_cliente.controller.dto.ServicosPrestadosDTO;
import com.devlu.futuresistema_cliente.utils.Notificacao;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.print.PrinterJob;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.Separator;
import javafx.scene.control.TextArea;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.net.URL;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.ResourceBundle;

/**
 * Controlador para a tela de relatório detalhado do cliente.
 */
@Component
public class RelatorioClienteImprimirFXController implements Initializable {

    @FXML
    private Label clientNameReportLabel;
    @FXML
    private TextArea relatorioTextArea;

    @Autowired
    private ClienteService clienteService;

    private ClientManagementCallback callback;

    @Autowired
    private ServicosPrestadosService servicosPrestadosService; // Injetar serviço de serviços prestados


    /**
     * ADIÇÃO: Método para injetar a referência do callback, permitindo o retorno à tela principal.
     *
     * @param callback A instância do callback a ser utilizada.
     */
    public void setCallback(ClientManagementCallback callback) {
        this.callback = callback;
    }

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // Nada de especial para inicializar aqui, os dados são carregados via carregarRelatorio()
    }

    /**
     * ADIÇÃO: Carrega os dados do relatório para um cliente específico.
     * Este método busca os detalhes do cliente e seu histórico de auditoria.
     *
     * @param clientId O ID do cliente para o qual o relatório será gerado.
     */
    public void carregarRelatorio(Long clientId) {
        try {
            ClienteDTO cliente = clienteService.findById(clientId);
            relatorioContent.getChildren().clear(); // limpa antes de adicionar

            if (cliente != null) {
                relatorioContent.getChildren().add(new Label("Nome: " + cliente.getNome()));
                relatorioContent.getChildren().add(new Label("Email: " + cliente.getEmail()));
                relatorioContent.getChildren().add(new Label("Telefone: " + cliente.getTelefone()));
                relatorioContent.getChildren().add(new Label("Status: " + cliente.getStatus()));

                if (cliente.getEndereco() != null) {
                    relatorioContent.getChildren().add(new Separator());
                    relatorioContent.getChildren().add(new Label("Endereço: " +
                            cliente.getEndereco().getLogradouro() + ", " +
                            cliente.getEndereco().getNumero() + " - " +
                            cliente.getEndereco().getBairro() + ", " +
                            cliente.getEndereco().getCidade() + " - " +
                            cliente.getEndereco().getEstado()));
                }

                List<ServicosPrestadosDTO> servicos = servicosPrestadosService.findDTOsByClienteId(clientId);
                relatorioContent.getChildren().add(new Separator());
                relatorioContent.getChildren().add(new Label("Serviços Prestados:"));

                if (!servicos.isEmpty()) {
                    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
                    for (ServicosPrestadosDTO sp : servicos) {
                        relatorioContent.getChildren().add(new Label(
                                "- " + sp.getDataServico().format(formatter) + " | " +
                                        sp.getServicoRealizado() + " | R$ " + sp.getValorCobrado()
                        ));
                    }
                } else {
                    relatorioContent.getChildren().add(new Label("Nenhum serviço prestado encontrado."));
                }
            } else {
                relatorioContent.getChildren().add(new Label("Cliente não encontrado."));
            }

        } catch (Exception e) {
            Notificacao.exibirMensagem("Erro", "Erro ao carregar relatório",
                    e.getMessage(), Alert.AlertType.ERROR);
            e.printStackTrace();
        }
    }

    /**
     * Fecha a janela de relatório e retorna à lista de clientes.
     *
     * @param event Evento de ação.
     */
    @FXML
    public void voltarParaListaClientes(ActionEvent event) {
        Stage stage = (Stage) relatorioContent.getScene().getWindow(); // usa o VBox
        stage.close();
        if (callback != null) {
            callback.selectClientListTab();
        }
    }


    @FXML
    private VBox relatorioContent; // Contêiner para as seções do relatório

    @FXML
    public void imprimirRelatorio(ActionEvent event) {
        PrinterJob job = PrinterJob.createPrinterJob();
        if (job != null && job.showPrintDialog(relatorioContent.getScene().getWindow())) {
            boolean success = job.printPage(relatorioContent);
            if (success) {
                job.endJob();
            }
        }
    }

    @FXML
    public void salvarComoPDF(ActionEvent event) {
        PrinterJob job = PrinterJob.createPrinterJob();
        if (job != null && job.showPrintDialog(relatorioContent.getScene().getWindow())) {
            // O usuário pode escolher "Salvar como PDF" na lista de impressoras
            boolean success = job.printPage(relatorioContent);
            if (success) {
                job.endJob();
            }
        }
    }

}