package org.gabriel.devdojo.generics;

import java.util.ArrayList;
import java.util.List;

class PetShop<T extends Animal> {
    private T animal;

    private List<T> animais;

    public static <T> void darBanho(T animal) {
        System.out.println("Dando banho em");
    }

    public static List<T> animaisNoPetShop(T animal) {

    }
}

abstract class Animal {
    private String nome;

    protected Animal(String nome) {
        this.nome = nome;
    }

    public void setNome(String n) {this.nome = n;}

    abstract void consulta();

    abstract void barulho();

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

    public void barulho() {
        System.out.println("auau");
    }
}

class Gato extends Animal {
    public Gato(String nome) {
        super(nome);
    }

    public void barulho() {
        System.out.println("miau");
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

        imprimeConsulta(arrG);
        System.out.println("---------------------");
        imprimeConsulta(arrC);

        System.out.println("---------------------");

        imprimeConsultaExtends(c);
        System.out.println("---------------------");
        imprimeConsultaExtends(g);
    }

    // O java não permite ter como parâmetro uma List<superClasse> e tentar passar como
    // argumento uma List<subClasse>, isso não compila ao passar uma Lista de cachorro onde aceita uma Lista de Animal,
    // nada impediria de tentar dar um new Gato dentro dela, afinal,
    // em tempo de compilação não teria como Java validar qual o tipo real do array de Animal para
    // então impedir a adição de um subtipo 'perigoso'.
    private static void imprimeConsulta(Animal[] animals) {
        for (Animal a : animals) {
            a.printNome();
        }
        //animals[0] = new Gato("Mano"); // se a lista passada for de cachorro vai dar erro
        // Precisamos de algo que nos ajude a passar de forma segura subclasses à um parâmetro de lista
    }

    /**
     * ? extends T =≥ aceita T e quaisquer subclasses
     * - somente para leitura/consumo/update de atributos, inserção ou remoção não são permitidos
     * - extends pode servir para interfaces caso implementadas em classes
     * - resumo: é garantido que todo elemento tenha seu limite máximo como T
     * **/
    private static void imprimeConsultaExtends(List<? extends Animal> animals) {
        for (Animal a : animals) {
            a.printNome();
            a.barulho();
        }
    }

    /**
     * ? super T =≥ aceita T e classes acima
     * - classes irmãs à T não são permitidas
     * - subclasses de T são permitidas, afinal elas passam no teste 'É UM' T
     * - nossa única garantia é do limite inferior, por isso toda leitura é feita com Object
     * - a adição deve ser feita passando um obj que passe no teste 'É UM' T
     * - Permite ler como Object
     * - Permite adicionar Animal, Cachorro ou Gato (subclasses...)
     * **/
    private static void imprimeConsultaSuper(List<? super Animal> animals) {
        for (Object a : animals) {
            a.toString();
        }
    }
}
