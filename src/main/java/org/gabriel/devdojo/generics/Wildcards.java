package org.gabriel.devdojo.generics;

import java.util.ArrayList;
import java.util.List;

abstract class Animal {
    private String nome;

    protected Animal(String nome) {
        this.nome = nome;
    }

    abstract void consulta();

    public void printNome() {
        System.out.println(STR."\{this.nome}");
    }
}

class Cachorro extends Animal {

    public Cachorro(String nome) {
        super(nome);
    }
    @Override
    public void consulta() {
        System.out.println("Consultando Cachorro");
    }
}

class Gato extends Animal {
    public Gato(String nome) {
        super(nome);
    }

    @Override
    public void consulta() {
        System.out.println("Consultando Gato");
    }
}

public class Wildcards {
    static void main() {
        List<Cachorro> c = new ArrayList<>();
        c.add(new Cachorro("Alfred"));
        c.add(new Cachorro("Tomás"));

        List<Gato> g = new ArrayList<>();
        g.add(new Gato("Negão"));
        g.add(new Gato("Félix"));

        Gato[] arrG = g.toArray(new Gato[0]);
        Cachorro[] arrC = c.toArray(new Cachorro[0]);

        imprimeConsulta(arrC);
        System.out.println("---------------------");
        imprimeConsulta(arrG);
    }

    // O java não permite ter como parâmetro uma List<superClasse> e tentar passar como
    // argumento uma List<subClasse>, isso não compila pois ao passar uma Lista de cachorro onde aceita uma Lista de Animal,
    // nada impediria de tentar dar um new Gato dentro dela, afinal, em tempo de compilação não teria como Java validar qual o tipo real do array de Animal para
    // então impedir a adição de um subtipo 'perigoso'.
    private static void imprimeConsulta(Animal[] animals) {
        for (Animal a : animals) {
            a.printNome();
        }
        if (animals instanceof Cachorro[]) {
            //animals[1] = new Gato("Erro");
            System.out.println("cachorro");
        }
        if (animals instanceof Gato[]) {
            //animals[1] = new Cachorro("Erro");
            System.out.println("gatinho");
        }
    }
}
