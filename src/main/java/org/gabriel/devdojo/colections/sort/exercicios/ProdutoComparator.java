package org.gabriel.devdojo.colections.sort.exercicios;

import java.util.Comparator;

public class ProdutoComparator {

    public static Comparator<Produto> POR_PRECO = Comparator.comparingDouble(Produto::getPreco);

    public static Comparator<Produto> POR_NOME  =  Comparator.comparing(
            Produto::getNome,
            Comparator.nullsLast(String.CASE_INSENSITIVE_ORDER)
    );

    public static Comparator<Produto> POR_ESTOQUE = Comparator.comparing(
            Produto::getEstoque
    ).reversed();
}
