// ===============================
// ARQUIVO: Televisao.java
// ===============================

package org.example;

// TV também implementa Ligavel
// porque também consegue
// ligar e desligar

public class Televisao implements Ligavel {

    @Override
    public void ligar() {

        // comportamento da TV
        System.out.println("TV ligada");
    }

    @Override
    public void desligar() {

        // comportamento da TV
        System.out.println("TV desligada");
    }
}