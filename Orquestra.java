/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package atividadeN2;

/**
 *
 * @author kenay
 */

public class Orquestra {

    public void apresentar() {
        System.out.println("A orquestra esta apresentando\n");

        // Cria os instrumentos diretamente
        Violino violino = new Violino("Violino");
        Piano piano = new Piano("Piano");
        Bateria bateria = new Bateria("Bateria");
        Saxofone saxofone = new Saxofone("Saxofone");

        // Chama o método tocar de cada instrumento
        violino.tocar();
        piano.tocar();
        bateria.tocar();
        saxofone.tocar();
    }

    // Método principal
    public static void main(String[] args) {
        Orquestra orquestra = new Orquestra();
        orquestra.apresentar();
    }
}
