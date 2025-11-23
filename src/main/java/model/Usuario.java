package model;

public class Usuario {

    private Long id; // Adicione esta linha para o ID
    private String nome;
    private int idade;
    private String cpf;
    private String telefone;
    private String rua;
    private String numero;
    private String cidade;
    private String estado;
    private String email;
    private String senha;

    // Construtor padrão (adicionado para a desserialização JSON do Spring Boot)
    public Usuario() {
    }

    // Novo construtor que inclui o ID (útil para recuperar do banco)
    public Usuario(Long id, String nome, int idade, String cpf, String telefone,
                   String rua, String numero, String cidade, String estado,
                   String email, String senha) {
        this.id = id;
        this.nome = nome;
        this.idade = idade;
        this.cpf = cpf;
        this.telefone = telefone;
        this.rua = rua;
        this.numero = numero;
        this.cidade = cidade;
        this.estado = estado;
        this.email = email;
        this.senha = senha;
    }

    // Construtor original (mantido por compatibilidade, se ainda usado)
    public Usuario(String nome, int idade, String cpf, String telefone,
                   String rua, String numero, String cidade, String estado,
                   String email, String senha) {
        this.nome = nome;
        this.idade = idade;
        this.cpf = cpf;
        this.telefone = telefone;
        this.rua = rua;
        this.numero = numero;
        this.cidade = cidade;
        this.estado = estado;
        this.email = email;
        this.senha = senha;
    }

    // Getter e Setter para ID
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNome() { return nome; }
    public int getIdade() { return idade; }
    public String getCpf() { return cpf; }
    public String getTelefone() { return telefone; }
    public String getRua() { return rua; }
    public String getNumero() { return numero; }
    public String getCidade() { return cidade; }
    public String getEstado() { return estado; }
    public String getEmail() { return email; }
    public String getSenha() { return senha; }

    public void setNome(String nome) { this.nome = nome; }
    public void setIdade(int idade) { this.idade = idade; }
    public void setCpf(String cpf) { this.cpf = cpf; }
    public void setTelefone(String telefone) { this.telefone = telefone; }
    public void setRua(String rua) { this.rua = rua; }
    public void setNumero(String numero) { this.numero = numero; }
    public void setCidade(String cidade) { this.cidade = cidade; }
    public void setEstado(String estado) { this.estado = estado; }
    public void setEmail(String email) { this.email = email; }
    public void setSenha(String senha) { this.senha = senha; }
}
