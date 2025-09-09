/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package leilao;

/**
 *
 * @author Aluno
 */

import java.util.Objects;

public class Produto {
    private String descricao;

    public Produto(String descricao) {
        this.descricao = Objects.requireNonNull(descricao, "descricao nao pode ser nula");
    }

    public String getDescricao() { return descricao; }

    public void setDescricao(String descricao) {
        this.descricao = Objects.requireNonNull(descricao, "descricao nao pode ser nula");
    }

    @Override
    public String toString() { return "Produto{" + descricao + '}'; }
}
