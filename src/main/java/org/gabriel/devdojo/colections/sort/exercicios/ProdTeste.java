package org.gabriel.devdojo.colections.sort.exercicios;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.time.LocalDate;
/**
 * Exercício 1 — Ordenação natural de produtos
 *
 * Implemente Comparable na classe Produto.
 *
 * Requisitos:
 * - A ordenação natural deve ser pelo ID.
 * - IDs menores devem aparecer primeiro.
 * - Utilize Collections.sort() para ordenar uma lista de produtos.
 *
 *
 Exercício 3 — Ordem decrescente

 Modifique temporariamente a ordenação natural de Produto.

 Requisitos:
 - Produtos com maior ID devem aparecer primeiro.
 - Utilize compareTo().
 - Não utilize métodos prontos de inversão de ordenação.
 * **/
public class ProdTeste {


    static void main() {
        List<Produto> produtos = new ArrayList<>();

        produtos.add(new Produto(5, "Mouse", 80.00, 15));
        produtos.add(new Produto(2, "Teclado", 150.00, 8));
        produtos.add(new Produto(8, "Monitor", 900.00, 4));
        produtos.add(new Produto(1, "Headset", 200.00, 12));
        produtos.add(new Produto(3, "Webcam", 120.00, 20));
        produtos.add(new Produto(7, "Mousepad", 80.00, 30));
        produtos.add(new Produto(6, "Microfone", 200.00, 5));
        produtos.add(new Produto(4, "Caixa de som", 150.00, 10));

        // 1
        Collections.sort(produtos);
        for (Produto p : produtos) {
            System.out.println(p.toString());
        }

        System.out.println("--------------------");
        // 3
        Collections.sort(produtos);
        for (Produto p : produtos) {
            System.out.println(p.toString());
        }

        System.out.println("--------------------");
        // 4
        Collections.sort(produtos, ProdutoComparator.POR_PRECO);
        for (Produto p : produtos) {
            System.out.println(p.toString());
        }

        System.out.println("--------------------");
        // 4
        Collections.sort(produtos, ProdutoComparator.POR_NOME);
        for (Produto p : produtos) {
            System.out.println(p.toString());
        }

        System.out.println("--------------------");
        // 4
        Collections.sort(produtos, ProdutoComparator.POR_ESTOQUE);
        for (Produto p : produtos) {
            System.out.println(p.toString());
        }
    }
}
