// ===============================
// ARQUIVO: Computador.java
// ===============================

package org.example;

// implements = aceita o contrato da interface
// Agora Computador É obrigado
// a possuir ligar() e desligar()

public class Computador implements Ligavel {

    // @Override significa:
    // "estou sobrescrevendo
    // um método da interface"

    @Override
    public void ligar() {

        // comportamento do computador
        System.out.println("Computador iniciando");
    }

    @Override
    public void desligar() {

        // comportamento do computador
        System.out.println("Computador desligando");
    }
}