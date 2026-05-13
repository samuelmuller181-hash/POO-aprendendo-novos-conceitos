package org.example;

//Essa classe vai ser a mãe das proximas classes, será dela que terá a caracteristicas mútuas que as outras terão
public class Animal {

    //Essas são as caracteristicas mutuas
    String nome;
    int idade;

    //Construtor
    public Animal(String nome, int idade) {

        this.nome = nome;
        this.idade = idade;
    }

}
