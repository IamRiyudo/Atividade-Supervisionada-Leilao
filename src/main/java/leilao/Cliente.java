/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package leilao;

/**
 *
 * @author Aluno
 */

import java.util.Objects;

public class Cliente {
    private String nome;
    private int idade;

    public Cliente(String nome, int idade) {
        this.nome = Objects.requireNonNull(nome, "nome nao pode ser nulo");
        if (idade < 0) throw new IllegalArgumentException("idade nao pode ser negativa");
        this.idade = idade;
    }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = Objects.requireNonNull(nome, "nome nao pode ser nulo"); }

    public int getIdade() { return idade; }
    public void setIdade(int idade) {
        if (idade < 0) throw new IllegalArgumentException("idade nao pode ser negativa");
        this.idade = idade;
    }

    @Override
    public String toString() { return "Cliente{" + nome + ", " + idade + "}"; }
}
