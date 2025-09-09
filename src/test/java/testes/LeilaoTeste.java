/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package testes;

/**
 *
 * @author Aluno
 */

import leilao.Leilao;
import leilao.Produto;
import leilao.Cliente;
import leilao.Lance;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class LeilaoTeste {

    @Test
    public void deveAdicionarLanceENaoPermitirEdicaoExternaDaLista() {
        Leilao leilao = new Leilao(new Produto("Item"));
        Cliente c = new Cliente("Ana", 19);
        leilao.incluirLance(new Lance(c, 100));

        assertEquals(1, leilao.getLances().size());
        assertThrows(UnsupportedOperationException.class, () -> leilao.getLances().add(new Lance(c, 200)));
    }
}

