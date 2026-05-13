package org.example;

//Essa classe terá as caracteristicas da classe Animal, isso acontece por conta do extends
public class Cachorro extends Animal {

    //aqui deve conter somente as mesma caracteristicas da classe mãe (seria a classe animal)
    public Cachorro(String nome, int idade) {

        // O super serve pra pegar as caracteristicas do contrutor, entao se tiver nome,idade,raça, isso tem que estar escrito aqui
        super(nome, idade);
    }
    //Aqui eu estou criando um metodo simples
    public void latir() {

        System.out.println("Au au");
    }
}