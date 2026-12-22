package org.gabriel.devdojo.colections;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ArrayToList {
    static void main() {
        List<Integer> numeros = new ArrayList<>();
        numeros.add(3);
        numeros.add(5);
        numeros.add(7);
        numeros.add(9);
        numeros.add(44);

        Integer[] arr = numeros.toArray(new Integer[0]);

        String[] nomes = {"Ana", "Bruno", "Carla"};
        List<String> listaMutavel = new ArrayList<>(Arrays.asList(nomes));
        List<String> listaImutavel = List.of(nomes);
    }
}
