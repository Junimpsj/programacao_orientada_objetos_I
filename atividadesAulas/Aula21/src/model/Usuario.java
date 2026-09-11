package model;

public class Usuario {
    
    private String nome;
    private String email;
    private String telefone;
    private String idade;
    private String profissao;

    public Usuario() {

    }

    public Usuario(String nome, String email, String telefone, String idade, String profissao) {

        this.nome = nome;
        this.email = email;
        this.telefone = telefone;
        this.idade = idade;
        this.profissao = profissao;

    }

}