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


public class Lance {
    private final Cliente cliente;
    private final double valorLance;

    public Lance(Cliente cliente, double valorLance) {
        this.cliente = Objects.requireNonNull(cliente, "cliente nao pode ser nulo");
        if (valorLance <= 0.0) throw new IllegalArgumentException("valor do lance deve ser positivo");
        this.valorLance = valorLance;
    }

    public Cliente getCliente() { return cliente; }
    public double getValorLance() { return valorLance; }

    @Override
    public String toString() { return "Lance{" + cliente + ", " + valorLance + "}"; }
}

