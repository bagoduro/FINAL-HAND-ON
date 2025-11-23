package service;

import java.util.List;

import org.springframework.stereotype.Service;

import exceptions.CPFInvalidoException;
import exceptions.EmailDuplicadoException;
import exceptions.ValidacaoException;
import model.Usuario;
import repository.UsuarioRepository;
import util.Validador;

@Service
public class UsuarioService {

    private final UsuarioRepository repo = new UsuarioRepository();

    public void cadastrar(Usuario u) {

        if (!Validador.nomeValido(u.getNome()))
            throw new ValidacaoException("Nome inválido!");

        if (!Validador.idadeValida(u.getIdade()))
            throw new ValidacaoException("Idade deve ser maior ou igual a 18!");

        if (!Validador.cpfValido(u.getCpf()))
            throw new CPFInvalidoException("CPF inválido!");

        if (!Validador.telefoneValido(u.getTelefone()))
            throw new ValidacaoException("Telefone inválido!");

        if (!Validador.emailValido(u.getEmail()))
            throw new ValidacaoException("Email inválido!");

        if (repo.emailExiste(u.getEmail()))
            throw new EmailDuplicadoException("Email já cadastrado!");

        if (!Validador.senhaValida(u.getSenha()))
            throw new ValidacaoException("Senha fraca!");

        repo.salvar(u);
    }

    public Usuario login(String email, String senha) {
        if (!Validador.emailValido(email)) {
            throw new ValidacaoException("Email inválido!");
        }
        return repo.findByEmailAndSenha(email, senha);
    }

    public List<Usuario> listarTodosUsuarios() {
        return repo.listarTodos();
    }
}
