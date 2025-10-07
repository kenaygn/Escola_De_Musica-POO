/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package atividadeN2;

/**
 *
 * @author kenay
 */

// Classe abstrata base
public abstract class Instrumento {
    protected String nome;

    public Instrumento(String nome) {
        this.nome = nome;
    }

    // Método abstrato que será implementado pelas subclasses
    public abstract void tocar();
}
