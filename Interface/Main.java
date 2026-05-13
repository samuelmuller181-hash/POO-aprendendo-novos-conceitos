// ===============================
// ARQUIVO: Main.java
// ===============================

package org.example;

public class Main {

    public static void main(String[] args) {

        // criando objeto computador
        Computador computador = new Computador();

        // chamando método ligar()
        computador.ligar();

        // chamando método desligar()
        computador.desligar();

        System.out.println();

        // criando objeto TV
        Televisao tv = new Televisao();

        // chamando métodos da TV
        tv.ligar();

        tv.desligar();
    }
}