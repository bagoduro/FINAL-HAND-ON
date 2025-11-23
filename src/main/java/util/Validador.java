package util;

public class Validador {

    public static boolean nomeValido(String nome) {
        return nome.matches("^[A-Za-zÀ-ÿ ]+$");
    }

    public static boolean idadeValida(int idade) {
        return idade >= 18;
    }

    public static boolean cpfValido(String cpf) {
        return cpf.matches("^\\d{3}\\.\\d{3}\\.\\d{3}-\\d{2}$");
    }

    public static boolean telefoneValido(String telefone) {
        return telefone.matches("^\\(\\d{2}\\) \\d{5}-\\d{4}$");
    }

    public static boolean emailValido(String email) {
        return email.matches("^[\\w.-]+@[\\w.-]+\\.\\w+$");
    }

    public static boolean senhaValida(String senha) {
        return senha.length() >= 8 &&
                senha.matches(".*[A-Z].*") &&
                senha.matches(".*\\d.*");
    }
}
