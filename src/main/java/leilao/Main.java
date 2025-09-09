/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package leilao;

/**
 *
 * @author Aluno
 */

public class Main {
    public static void main(String[] args) {
        Produto produto = new Produto("PlayStation 5");
        Cliente joao = new Cliente("João", 25);
        Cliente maria = new Cliente("Maria", 30);
        Cliente ana = new Cliente("Ana", 22);

        Leilao leilao = new Leilao(produto);
        leilao.incluirLance(new Lance(joao, 2500.00));
        leilao.incluirLance(new Lance(maria, 3000.00));
        leilao.incluirLance(new Lance(ana, 2000.00));

        Avaliador avaliador = new Avaliador();
        avaliador.avaliar(leilao);

        System.out.println("Maior lance: " + avaliador.maiorLance());
        System.out.println("Menor lance: " + avaliador.menorLance());
    }
}

