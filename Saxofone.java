/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package atividadeN2;

/**
 *
 * @author kenay
 */
public class Saxofone extends Instrumento {

    public Saxofone(String nome) {
        super(nome);
    }

    @Override
    public void tocar() {
        System.out.println(nome + " está tocando");
    }
}
