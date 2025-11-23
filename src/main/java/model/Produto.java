package model;

import java.time.LocalDate;

public class Produto {
    private Long id;
    private String nome;
    private LocalDate validade;
    private int quantidade;
    private String lote;
    private String tipo;
    private Long usuarioId; // Para associar o produto a um usuário

    public Produto() {
    }

    public Produto(Long id, String nome, LocalDate validade, int quantidade, String lote, String tipo, Long usuarioId) {
        this.id = id;
        this.nome = nome;
        this.validade = validade;
        this.quantidade = quantidade;
        this.lote = lote;
        this.tipo = tipo;
        this.usuarioId = usuarioId;
    }

    // Getters
    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public LocalDate getValidade() {
        return validade;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public String getLote() {
        return lote;
    }

    public String getTipo() {
        return tipo;
    }

    public Long getUsuarioId() {
        return usuarioId;
    }

    // Setters
    public void setId(Long id) {
        this.id = id;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setValidade(LocalDate validade) {
        this.validade = validade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }

    public void setLote(String lote) {
        this.lote = lote;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public void setUsuarioId(Long usuarioId) {
        this.usuarioId = usuarioId;
    }
}