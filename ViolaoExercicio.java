/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package atividadeN2;

/**
 *
 * @author kenay
 */
public class ViolaoExercicio extends InstrumentoMusical {

    public ViolaoExercicio(String nome, String material, int quantidadeCordas) {
        super(nome, material, quantidadeCordas);
    }

    @Override
    public void afinar() {
        System.out.println(nome + " está afinando.");
    }

    @Override
    public void tocar() {
        System.out.println(nome + " está tocando.");
    }
}