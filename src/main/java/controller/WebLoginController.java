package controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import exceptions.CPFInvalidoException;
import exceptions.EmailDuplicadoException;
import exceptions.ValidacaoException;
import model.Usuario;
import service.UsuarioService;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/login")
public class WebLoginController {

    @Autowired
    private UsuarioService service;

    @PostMapping
    public ResponseEntity<?> login(@RequestBody Usuario usuario) {
        try {
            Usuario u = service.login(usuario.getEmail(), usuario.getSenha());
            if (u != null) {
                Map<String, Object> userInfo = new HashMap<>();
                userInfo.put("id", u.getId()); // Retorna apenas o ID
                userInfo.put("nome", u.getNome()); // Retorna apenas o nome
                return ResponseEntity.ok(userInfo);
            } else {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Email ou senha inválidos.");
            }
        } catch (ValidacaoException ve) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Erro: " + ve.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Erro inesperado: " + e.getMessage());
        }
    }
}
