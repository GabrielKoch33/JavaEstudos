package org.gabriel.devdojo.streams.testeComStreams;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class Teste2 {
    static void main() {
        List<List<String>> empresa = new ArrayList<>();

        List<String> backend = new ArrayList<>(List.of("Ana", "Bruno", "Carlos", "Diego"));
        List<String> dados = new ArrayList<>(List.of("Beatriz", "Eduardo", "Fernanda"));
        List<String> infraestrutura = new ArrayList<>(List.of("Gabriel", "Helena", "Igor"));
        List<String> produto = new ArrayList<>(List.of("Julia", "Lucas", "Mariana"));

        empresa.add(backend);
        empresa.add(dados);
        empresa.add(infraestrutura);
        empresa.add(produto);

        empresa.stream()
                .flatMap(Collection::stream) // usado para trabalhar com elementos aninhados (subList -> subList.stream())
                .forEach(System.out::println);


    }
}
