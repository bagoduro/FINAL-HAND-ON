package controller;

import exceptions.CPFInvalidoException;
import exceptions.EmailDuplicadoException;
import exceptions.ValidacaoException;
import model.Usuario;
import service.UsuarioService;

public class CadastroController {

    private UsuarioService service = new UsuarioService();

    public String cadastrar(String nome, String idade, String cpf, String telefone,
                            String rua, String numero, String cidade, String estado,
                            String email, String senha) {

        try {
            // 1. Validação de campos obrigatórios
            if (nome.trim().isEmpty()) throw new ValidacaoException("O campo Nome é obrigatório.");
            if (idade.trim().isEmpty()) throw new ValidacaoException("O campo Idade é obrigatório.");
            if (cpf.trim().isEmpty()) throw new ValidacaoException("O campo CPF é obrigatório.");
            if (telefone.trim().isEmpty()) throw new ValidacaoException("O campo Telefone é obrigatório.");
            if (rua.trim().isEmpty()) throw new ValidacaoException("O campo Rua é obrigatório.");
            if (numero.trim().isEmpty()) throw new ValidacaoException("O campo Número é obrigatório.");
            if (cidade.trim().isEmpty()) throw new ValidacaoException("O campo Cidade é obrigatório.");
            if (estado.trim().isEmpty()) throw new ValidacaoException("O campo UF é obrigatório.");
            if (email.trim().isEmpty()) throw new ValidacaoException("O campo Email é obrigatório.");
            if (senha.trim().isEmpty()) throw new ValidacaoException("O campo Senha é obrigatório.");

            // 2. Validação de formato (Idade)
            int idadeInt;
            try {
                idadeInt = Integer.parseInt(idade);
            } catch (NumberFormatException nfe) {
                throw new ValidacaoException("O campo Idade deve ser um número inteiro válido.");
            }

            // 3. Validação de idade mínima (se for o caso, embora o service já faça isso, é bom ter a conversão protegida)
            // A validação de idade mínima será feita no service, mas a conversão para int está protegida.

            Usuario u = new Usuario(
                    nome,
                    idadeInt,
                    cpf,
                    telefone,
                    rua,
                    numero,
                    cidade,
                    estado,
                    email,
                    senha
            );

            service.cadastrar(u);
            return "Cadastro realizado com sucesso!";

        } catch (ValidacaoException | CPFInvalidoException | EmailDuplicadoException ve) {
            return "Erro: " + ve.getMessage();
        } catch (Exception e) {
            // Para erros inesperados, como problemas de I/O ou outros
            return "Erro inesperado: " + e.getMessage();
        }
    }
}
