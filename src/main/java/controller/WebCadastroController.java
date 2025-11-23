package controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import exceptions.CPFInvalidoException;
import exceptions.EmailDuplicadoException;
import exceptions.ValidacaoException;
import model.Usuario;
import service.UsuarioService;

@RestController
@RequestMapping("/cadastrar")
public class WebCadastroController {

    @Autowired
    private UsuarioService service;

    @PostMapping
    public String cadastrar(@RequestBody Usuario usuario) {

        try {
            service.cadastrar(usuario);
            return "Cadastro realizado com sucesso!";

        } catch (ValidacaoException | CPFInvalidoException | EmailDuplicadoException ve) {
            return "Erro: " + ve.getMessage();
        } catch (Exception e) {
            return "Erro inesperado: " + e.getMessage();
        }
    }
}
