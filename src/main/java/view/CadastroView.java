package view;

import controller.CadastroController;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class CadastroView {

    public void start(Stage stage) {

        VBox box = new VBox(8);
        box.setPadding(new Insets(10));

        TextField tfNome = new TextField();
        tfNome.setPromptText("Nome completo");

        TextField tfIdade = new TextField();
        tfIdade.setPromptText("Idade");

        TextField tfCpf = new TextField();
        tfCpf.setPromptText("CPF (000.000.000-00)");

        TextField tfTelefone = new TextField();
        tfTelefone.setPromptText("(DD) 00000-0000");

        TextField tfRua = new TextField();
        tfRua.setPromptText("Rua");

        TextField tfNumero = new TextField();
        tfNumero.setPromptText("Número");

        TextField tfCidade = new TextField();
        tfCidade.setPromptText("Cidade");

        TextField tfEstado = new TextField();
        tfEstado.setPromptText("UF");

        TextField tfEmail = new TextField();
        tfEmail.setPromptText("Email");

        PasswordField pfSenha = new PasswordField();
        pfSenha.setPromptText("Senha");

        Button btnCadastrar = new Button("Cadastrar");

        Label lbl = new Label();

        // helper to reset field styles
        Runnable resetStyles = () -> {
            String s = "";
            tfNome.setStyle(s);
            tfIdade.setStyle(s);
            tfCpf.setStyle(s);
            tfTelefone.setStyle(s);
            tfRua.setStyle(s);
            tfNumero.setStyle(s);
            tfCidade.setStyle(s);
            tfEstado.setStyle(s);
            tfEmail.setStyle(s);
            pfSenha.setStyle(s);
        };

        btnCadastrar.setOnAction(e -> {
            CadastroController c = new CadastroController();
            String resp = c.cadastrar(
                    tfNome.getText(),
                    tfIdade.getText(),
                    tfCpf.getText(),
                    tfTelefone.getText(),
                    tfRua.getText(),
                    tfNumero.getText(),
                    tfCidade.getText(),
                    tfEstado.getText(),
                    tfEmail.getText(),
                    pfSenha.getText()
            );

            // default: reset previous styles
            resetStyles.run();

            if (resp != null && resp.startsWith("Erro:")) {
                lbl.setStyle("-fx-text-fill: red;");
                lbl.setText(resp);

                // also show an alert to make the error more visible
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Erro de Validação");
                alert.setHeaderText(null);
                alert.setContentText(resp);
                alert.showAndWait();

                // highlight likely fields based on message content
                String lower = resp.toLowerCase();
                if (lower.contains("nome")) tfNome.setStyle("-fx-border-color: red; -fx-border-width: 2px;");
                if (lower.contains("idade")) tfIdade.setStyle("-fx-border-color: red; -fx-border-width: 2px;");
                if (lower.contains("cpf")) tfCpf.setStyle("-fx-border-color: red; -fx-border-width: 2px;");
                if (lower.contains("telefone")) tfTelefone.setStyle("-fx-border-color: red; -fx-border-width: 2px;");
                if (lower.contains("rua") || lower.contains("endereço") || lower.contains("endereco")) tfRua.setStyle("-fx-border-color: red; -fx-border-width: 2px;");
                if (lower.contains("número") || lower.contains("numero")) tfNumero.setStyle("-fx-border-color: red; -fx-border-width: 2px;");
                if (lower.contains("cidade")) tfCidade.setStyle("-fx-border-color: red; -fx-border-width: 2px;");
                if (lower.contains("uf") || lower.contains("estado")) tfEstado.setStyle("-fx-border-color: red; -fx-border-width: 2px;");
                if (lower.contains("email")) tfEmail.setStyle("-fx-border-color: red; -fx-border-width: 2px;");
                if (lower.contains("senha")) pfSenha.setStyle("-fx-border-color: red; -fx-border-width: 2px;");

            } else {
                lbl.setStyle("-fx-text-fill: green;");
                lbl.setText(resp);
                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setTitle("Sucesso");
                alert.setHeaderText(null);
                alert.setContentText(resp);
                alert.showAndWait();
            }
        });

        box.getChildren().addAll(tfNome, tfIdade, tfCpf, tfTelefone,
                tfRua, tfNumero, tfCidade, tfEstado, tfEmail, pfSenha,
                btnCadastrar, lbl);

        stage.setScene(new Scene(box, 350, 500));
        stage.setTitle("Cadastro Simples");
        stage.show();
    }
}
