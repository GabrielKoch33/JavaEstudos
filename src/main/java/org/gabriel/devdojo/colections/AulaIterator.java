package org.gabriel.devdojo.colections;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

public class AulaIterator {
    public static class Pessoa implements Comparable<Pessoa>{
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

        @Override
        public int compareTo(Pessoa p) {
            return Long.compare(id, p.getId());
        }
    }

    /**
     * Iterator é uma forma de remover e alterar coleções em tempo de execução.
     * Sem um iterator, ao tentar remover ou adicionar elementos à uma coleção durante algum loop,
     * o java estoura um erro de operação.
     * Com iterator podemos fazer essa operação de forma segura pois ao remover, o mesmo atualiza os ponteiros e variaveis
     * usadas pelo java para calcular loops
     * **/
    static void main() {
        Pessoa p1 = new Pessoa(3L,"Gabriel", 19);
        Pessoa p2 = new Pessoa(4L,"Ana", 45);
        Pessoa p3 = new Pessoa(1L,"Zeca", 56);
        Pessoa p4 = new Pessoa(6L,"Matheus", 6);
        Pessoa p5 = new Pessoa(5L,"Gabriel", 34);

        List<Pessoa> pessoas = new ArrayList<>();
        pessoas.add(p1);
        pessoas.add(p2);
        pessoas.add(p3);
        pessoas.add(p4);
        pessoas.add(p5);

        Iterator<Pessoa> itPessoas = pessoas.iterator();
        while (itPessoas.hasNext()) {
            if(itPessoas.next().getIdade() < 18) {
                itPessoas.remove();
                // métodos .remove pertencem ao iterator e não deve ser substituído pelo remove da lista
            }
        }
        // ou
        pessoas.removeIf(p -> p.getIdade() < 18);
    }
}
