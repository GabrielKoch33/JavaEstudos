package org.gabriel.devdojo.colections.sort.exercicios;

import java.util.Comparator;

public class TransacaoComparador {

    public static Comparator<Transacao> POR_VALOR = Comparator.comparing(Transacao::getValor).reversed();

     public static Comparator<Transacao> POR_VALOR_NOME_ID = Comparator.comparing(Transacao::getValor)
                                                            .thenComparing(Transacao::getDescricao)
                                                            .thenComparing(Transacao::getId);

}
