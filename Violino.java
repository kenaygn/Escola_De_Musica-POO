package atividadeN2;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author kenay
 */
public class Violino extends Instrumento {

    public Violino(String nome) {
        super(nome);
    }

    @Override
    public void tocar() {
        System.out.println(nome + " está tocando.");
    }
}
