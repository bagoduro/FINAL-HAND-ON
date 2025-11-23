package app;

import javafx.application.Application;
import javafx.stage.Stage;
import view.CadastroView;
import repository.UsuarioRepository;

public class RunApp extends Application {

    static {
        new UsuarioRepository().criarTabela();
    }

    @Override
    public void start(Stage stage) {
        new CadastroView().start(stage);
    }

    public static void main(String[] args) {
        launch(args);
    }
}
