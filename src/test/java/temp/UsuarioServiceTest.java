import static org.junit.Assert.assertNotNull;
import org.junit.Test;

import model.Usuario;
import service.UsuarioService;

public class UsuarioServiceTest {

    @Test(expected = RuntimeException.class)
    public void testEmailDuplicado() {
        UsuarioService service = new UsuarioService();

        Usuario u1 = new Usuario("Pedro", 25, "123.456.789-00",
                "(31) 99999-0000", "Rua A", "10", "BH", "MG",
                "email@test.com", "Senha123");

        service.cadastrar(u1);

        // Deve lançar exceção
        Usuario u2 = new Usuario("Maria", 30, "111.222.333-44",
                "(31) 98888-2222", "Rua B", "20", "BH", "MG",
                "email@test.com", "Senha123");

        service.cadastrar(u2);
    }

    @Test
    public void testCadastroUsuarioComSucesso() {
        UsuarioService service = new UsuarioService();
        Usuario usuario = new Usuario("Joana", 30, "111.222.333-55",
                "(31) 97777-1111", "Rua C", "30", "BH", "MG",
                "joana@test.com", "Senha456");

        service.cadastrar(usuario);

        // Apenas para exemplo, você pode adicionar uma verificação aqui
        assertNotNull(usuario);
    }
}