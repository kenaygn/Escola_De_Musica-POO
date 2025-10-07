/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package atividadeN2;

/**
 *
 * @author kenay
 */
public class EscolaMusica {

    public static void main(String[] args) {
        System.out.println("Iniciando a Orquestra\n");

        // Array de instrumentos
        InstrumentoMusical[] banda = new InstrumentoMusical[4];

        banda[0] = new ViolaoExercicio("Violão Clássico", "Madeira", 6);
        banda[1] = new PianoExercicio("Piano de Cauda", "Madeira e Metal", 230);
        banda[2] = new BateriaExercicio("Bateria Acústica", "Madeira e Metal", 0);
        banda[3] = new SaxofoneExercicio("Saxofone", "Metal", 0);

        // Afinando instrumentos
        System.out.println("Afinando Instrumentos");
        for (InstrumentoMusical i : banda) {
            i.afinar();
        }

        System.out.println("Tocando Instrumentos");
        for (InstrumentoMusical i : banda) {
            i.tocar();
        }

        System.out.println("Informacoes do Instrumento 1");
        banda[0].mostrarInformacoes();
    }
}
