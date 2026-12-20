package org.gabriel.devdojo.colections.sort.comparator;

import java.util.*;

/**
 * Um comparator nos ajuda a sobrecarregar métodos de ordenação já existentes.
 * Ao passar um Comparator à um método sort(), essa lista usará esse método para ordenar.
 * Ou seja, um Comparator tem preferência sobre a ordenação da lista/classe
 * **/
class PessoaComparatorByAge implements Comparator<Pessoa> {

    @Override
    public int compare(Pessoa o1, Pessoa o2) {
        return Integer.compare(o1.getIdade(), o2.getIdade());
    }
}


public class Pessoa {
    private Long id;
    private String nome;
    private int idade;

    public Pessoa(Long id, String nome, int idade) {
        this.id = id;
        this.nome = nome;
        this.idade = idade;
    }

    public Long getId() {
        return this.id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    @Override
    public boolean equals(Object o) {
        if (o == this) return true;
        if (o == null || o.getClass() != this.getClass()) return false;

        Pessoa p = (Pessoa) o;

        return Objects.equals(id, p.getId()) &&
                Objects.equals(idade, p.getIdade()) &&
                Objects.equals(nome, p.getNome());
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, nome, idade);
    }

    static void main() {
        Pessoa p1 = new Pessoa(3L, "Gabriel", 19);
        Pessoa p2 = new Pessoa(4L, "Ana", 45);
        Pessoa p3 = new Pessoa(1L, "Zeca", 56);
        Pessoa p4 = new Pessoa(6L, "Matheus", 6);
        Pessoa p5 = new Pessoa(5L, "Gabriel", 34);

        List<Pessoa> pessoas = new ArrayList<>(List.of(p1, p2, p3, p4, p5));

        System.out.println("----------------");

        //Collections.sort(pessoas);
        for (Pessoa p : pessoas) {
            System.out.println(STR."\{p.getId()} - \{p.getNome()} - \{p.getIdade()}");
        }

        System.out.println("----------------");

        Collections.sort(pessoas, new PessoaComparatorByAge());
        //pessoas.sort(new PessoaComparatorByAge());
        for (Pessoa p : pessoas) {
            System.out.println(STR."\{p.getId()} - \{p.getNome()} - \{p.getIdade()}");
        }
    }
}