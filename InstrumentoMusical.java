/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package atividadeN2;

/**
 *
 * @author kenay
 */

public abstract class InstrumentoMusical {
    protected String nome;
    protected String material;
    protected int quantidadeCordas;

    public InstrumentoMusical(String nome, String material, int quantidadeCordas) {
        this.nome = nome;
        this.material = material;
        this.quantidadeCordas = quantidadeCordas;
    }

    public abstract void afinar();
    public abstract void tocar();

    public void mostrarInformacoes() {
        System.out.println("Nome: " + nome);
        System.out.println("Material: " + material);
        System.out.println("Quantidade de cordas: " + quantidadeCordas);
    }
}