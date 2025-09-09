/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package testes;

/**
 *
 * @author Aluno
 */

import leilao.Cliente;
import leilao.Lance;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class LanceTeste {

    @Test
    public void deveRejeitarValorZeroOuNegativo() {
        Cliente c = new Cliente("João", 20);
        assertThrows(IllegalArgumentException.class, () -> new Lance(c, 0));
        assertThrows(IllegalArgumentException.class, () -> new Lance(c, -10));
    }

    @Test
    public void deveRejeitarClienteNulo() {
        assertThrows(NullPointerException.class, () -> new Lance(null, 10));
    }
}
