package com.devlu.futuresistema_cliente.controller.controllerFX;

import com.devlu.futuresistema_cliente.controller.controllerFX.utilities.AppContext;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.layout.StackPane;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
public class TelaInicialFXController {

    @FXML
    private StackPane conteudoCentral;

    @FXML
    private void abrirListaClientes(ActionEvent event) {
        System.out.println("Abrir lista de clientes...");

        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/gerenciadorClientes.fxml"));
            loader.setControllerFactory(AppContext.getApplicationContext()::getBean);

            Parent telaCliente = loader.load(); // NÃO forçar cast para StackPane se for BorderPane

            conteudoCentral.getChildren().setAll(telaCliente); // substitui conteúdo atual

        } catch (IOException e) {
            e.printStackTrace();
        } catch (NullPointerException e) {
            System.err.println("Erro: Algum bean não foi injetado corretamente.");
        }
    }


    @FXML
    private void abrirCadastroCliente(ActionEvent event) {
        System.out.println("Abrir cadastro de cliente...");
        // TODO: trocar conteúdo do StackPane com FXML de cadastro
    }

    @FXML
    private void abrirEditarCliente(ActionEvent event) {
        System.out.println("Abrir edição de cliente...");
        // TODO: trocar conteúdo do StackPane com FXML de edição
    }

    @FXML
    private void abrirServicosPrestados(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/servicos_prestados.fxml")); // ✅ CAMINHO CORRETO
            loader.setControllerFactory(AppContext.getApplicationContext()::getBean); // se estiver usando Spring

            Parent telaServicos = loader.load();

            conteudoCentral.getChildren().setAll(telaServicos);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

}
