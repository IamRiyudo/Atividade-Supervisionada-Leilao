/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package leilao;

/**
 *
 * @author Aluno
 */

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;


public class Leilao {
    private final Produto produto;
    private final List<Lance> lances = new ArrayList<>();

    public Leilao(Produto produto) {
        this.produto = Objects.requireNonNull(produto, "produto nao pode ser nulo");
    }

    public void incluirLance(Lance lance) {
        lances.add(Objects.requireNonNull(lance, "lance nao pode ser nulo"));
    }

    public Produto getProduto() { return produto; }

    public List<Lance> getLances() {
        return Collections.unmodifiableList(lances);
    }
}

