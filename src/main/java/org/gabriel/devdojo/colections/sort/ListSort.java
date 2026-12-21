package org.gabriel.devdojo.colections.sort;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
/**
 * Comparable usa-se quando preciso que uma coleção de objetos de uma classe X — que implemente Comparable<> e sobrescreva compareTo() — seja organizada por um identificador comum,
 * como um ID de registro, matrícula, número serial, data, etc.
 * Dessa forma, sempre que Collections.sort(listaObj) for chamado, é garantido que será entregue uma ordem comum e "esperada" para tais dados.
 *
 * Comparator usa-se quando objetos de uma classe podem ser ordenados de outras formas além da padrão esperada.
 * Usa-se o Comparator como alternativa à forma padrão configurada de ordenação; assim, não alteramos o comportamento já utilizado por um sistema ou definido como regra.
 * Outra utilidade é para ordenações encadeadas, servindo para desempatar e ordenar por múltiplos campos.
 * Apesar de o método compare receber dois objetos ao invés de um (como é o caso do compareTo), sua lógica interna acaba sendo basicamente a mesma, apenas com outro nome.
 * Por isso, as melhores formas de usar um Comparator para criar ordenações personalizáveis são:
 * • Lambdas (ainda vou aprender a usar)
 * • Atributos static (constantes) criados a partir de Comparator.*, que servem para reutilizar comportamentos quando necessário
 * • Classes próprias (para regras muito complexas)
 *
 * Ambos os métodos (compare e compareTo) são chamados pelo próprio Java dentro do sort(). Assim, basta o programador declarar sua implementação e o Java cuida da chamada deles dentro do algoritmo de ordenação.
 * Outro ponto interessante dos Comparator é quando você precisa ordenar classes de uma biblioteca externa e não pode colocar um Comparable na assinatura delas.
 * Resumo de chamadas:
 * • Collections.sort(colecao, comparator) — Usa a regra externa definida no Comparator.
 * • Collections.sort(colecao) — Usa a ordem natural. Caso a lista contenha objetos personalizados, a classe deve implementar Comparable; caso seja de Wrappers de primitivos (ou String, LocalDate, etc.), não é necessário implementar nada, pois eles já possuem o compareTo().
 * **/
public class ListSort {

    static void main() {
        List<Double> saldos   = new ArrayList<>(List.of(1020D, 32424D, 21D, 908D, 54532D));
        List<String> nomes    = new ArrayList<>(List.of("Bernardo","Xuxa","Gabriel","Marcos","Júlia"));
        List<Integer> numeros = new ArrayList<>(List.of(102, 324, 21, 98, 545));

        // altera a lista original
        Collections.sort(saldos);
        Collections.sort(nomes);
        Collections.sort(numeros);

        System.out.println(saldos);
        System.out.println(nomes);
        System.out.println(numeros);

    }
}
