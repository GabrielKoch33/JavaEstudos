package org.gabriel.devdojo.colections.sort.exercicios;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.time.LocalDate;
/**
 * Implemente Comparable na classe Transacao.
 *
 * Requisitos:
 * - A ordenação natural deve ser pela data.
 * - Transações mais antigas devem aparecer primeiro.
 * - Utilize Collections.sort().
 * **/
public class TranTeste {
    static void main(String[] args) {
        List<Transacao> transacoes = new ArrayList<>();

        transacoes.add(new Transacao(1, "Salário", 3000.00, LocalDate.of(2026, 5, 10)));
        transacoes.add(new Transacao(2, "Mercado", 250.00, LocalDate.of(2026, 5, 2)));
        transacoes.add(new Transacao(3, "Internet", 100.00, LocalDate.of(2026, 5, 15)));
        transacoes.add(new Transacao(4, "Aluguel", 1200.00, LocalDate.of(2026, 5, 5)));
        transacoes.add(new Transacao(5, "Transporte", 180.00, LocalDate.of(2026, 5, 3)));
        transacoes.add(new Transacao(6, "Freelance", 1200.00, LocalDate.of(2026, 5, 10)));
        transacoes.add(new Transacao(7, "Academia", 100.00, LocalDate.of(2026, 5, 15)));
        transacoes.add(new Transacao(8, "Restaurante", 250.00, LocalDate.of(2026, 5, 2)));

        Collections.sort(transacoes, Collections.reverseOrder());
        for (Transacao t : transacoes) {
            System.out.println(t.toString());
        }
    }
}
