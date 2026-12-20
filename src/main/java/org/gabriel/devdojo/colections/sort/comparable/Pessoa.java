package org.gabriel.devdojo.colections.sort.comparable;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * Naturalmente, o Java e suas listas só sabem ordenar valores que tem uma ordem natural/padrão,
 * como Inteiros (1,2,3.. ou 3,2,1..), Strings (a,b,c... ou z,y,x) entre outros.
 * Mas e quando necessitamos ordenar um objeto mais particular tipo um Usuario, Produto ou
 * qualquer outra classe criada por nós?
 * Nesse caso usamos o Comparable, onde atráves de compareTo ele compara dois objetos com base
 * em um atributo específico
 * **/
public class Pessoa implements Comparable<Pessoa>{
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

    /*
     * Todas classe de tipo (Long, Double, String, Date, Integer...) implementa Comparable, dessa forma podemos deixar o código enxuto
     * Para tipo primitivos (não-wrappers), devemos converter em wrapper antes
     * */
    @Override
    public int compareTo(Pessoa p) {
        // if (id < p.getId()) return -1;         negativo if this < p
        // if (id.equals(p.getId())) return 0;    zero     if this == p
        // else return 1;                         positivo if this > p

        //return id.compareTo(p.getId());
        //return nome.compareTo(p.getNome());
        return Integer.compare(idade, p.getIdade());
        //return Integer.valueOf(idade).compareTo(p.getIdade());
    }

    static void main() {
        Pessoa p1 = new Pessoa(3L,"Gabriel", 19);
        Pessoa p2 = new Pessoa(4L,"Ana", 45);
        Pessoa p3 = new Pessoa(1L,"Zeca", 56);
        Pessoa p4 = new Pessoa(6L,"Matheus", 6);
        Pessoa p5 = new Pessoa(5L,"Gabriel", 34);

        List<Pessoa> pessoas = new ArrayList<>(List.of(p1,p2,p3,p4,p5));

        System.out.println("----------------");
        // para ordenar uma lista de objetos,
        // precisamos implementar na classe a interface Comparable e o método compareTo()
        Collections.sort(pessoas);
        for (Pessoa p : pessoas) {
            System.out.println(STR."\{p.getId()} - \{p.getNome()} - \{p.getIdade()}");
        }
    }
}
