package org.gabriel.devdojo.lambdas;

import java.util.*;

// recebe T..., retorna bool
@FunctionalInterface
interface myPredicate<T> {
    boolean filter(T e);
}

// recebe T, retorna void
@FunctionalInterface
interface myConsumer<T> {
    void print(T e);
}

// recebe T, retornar R
@FunctionalInterface
interface myFunction<T, R> {
     R convert(T e);
}

// não recebe nada, retorna T
@FunctionalInterface
interface mySupplier<T> {
    List<T> criaLista();
}

class ComparatorInt {
    static Comparator<Integer> porNumero = Comparator.comparingInt(Integer::intValue);

}
/**
 * Lambdas: <br></br><br></br>
 * lambdas são utilizadas em conjunto com uma interface, a interface deve ter apenas um método abstrato, sendo ela uma interface funcional <br></br><br></br>
 * Nem toda interface funcional precisa virar uma lambda, mas toda lambda surge de uma interface funcional<br></br><br></br>
 * Os parâmetros e retorno do método abstrato definem a estrutura da lambda
 * **/
public class Teste {

    static void main() {
        List<String> lista = new ArrayList<>(Arrays.asList("Abacaxi","Melão","Pera", null ,"Banana", null, null,"Uva","Caju"));
        List<Integer> listaInt = new ArrayList<>(Arrays.asList(1,2,4, null ,6, null, null,11,87));

        lista.sort(Comparator.nullsFirst(Comparator.comparing(String::valueOf)));

        myPredicate<String> predicate = s -> s.startsWith("A");
        myConsumer          consumer  = s -> System.out.println(s);
        myFunction<String, Integer> function = s -> s.length();
        mySupplier<Integer> supplier  = () -> new ArrayList<>();


        percorreLista(lista, s -> s != null, s -> System.out.println(s), s ->  "[NULL]", () -> new ArrayList<>());
    }

    // pior codigo do mundo
    public static <T, R> void percorreLista(List<T> lista, myPredicate<T> p, myConsumer<T> c, myFunction<T,R> f, mySupplier s) {
        List<T> listaFiltrada = s.criaLista();
        for (T e : lista) {
            if (p.filter(e)) {
                listaFiltrada.add(e);
                c.print(e);
            } else {
                R item = (f.convert(e));
                listaFiltrada.add((T)item);
                c.print((T)item);
            }
        }

    }
}
