/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package testes;

/**
 *
 * @author Aluno
 */

import leilao.Avaliador;
import leilao.Cliente;
import leilao.Lance;
import leilao.Leilao;
import leilao.Produto;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class AvaliadorTeste {

    private Leilao leilao;
    private Avaliador avaliador;

    @BeforeEach
    public void iniciarCenario() {
        Produto produto = new Produto("PlayStation 5");

        Cliente joao = new Cliente("João", 25);
        Cliente maria = new Cliente("Maria", 30);
        Cliente ana   = new Cliente("Ana", 22);

        leilao = new Leilao(produto);
        leilao.incluirLance(new Lance(joao, 2500.00));
        leilao.incluirLance(new Lance(maria, 3000.00));
        leilao.incluirLance(new Lance(ana, 2000.00));

        avaliador = new Avaliador();
        avaliador.avaliar(leilao);
    }

    @Test
    public void testarMaiorLance() {
        assertEquals(3000.00, avaliador.maiorLance(), 0.0001);
    }

    @Test
    public void testarMenorLance() {
        assertEquals(2000.00, avaliador.menorLance(), 0.0001);
    }
}

