package org.gabriel.devdojo.lambdas;

import org.gabriel.devdojo.poo.classes.finalStaticModifiers.Anime;

import java.util.*;

// recebe T retorna bool
@FunctionalInterface
interface myPredicate<T> {
    boolean filter(T e);
}

// recebe T, retorna void
@FunctionalInterface
interface myConsumer<T> {
    void print(T e);
}

// recebe T, retorna R
@FunctionalInterface
interface myFunction<T, R> {
     R convert(T e);
}

// não recebe nada, retorna T
@FunctionalInterface
interface mySupplier<T> {
    List<T> criaLista();
}

// recebe 2 T, retorna int
@FunctionalInterface
interface myComparator<T> {
    int compararObjetos(T o1, T o2);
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

    /**
     * A variável predicate guarda um objeto da interface myPredicate, encapsulando a lambda associada ao método abstrato da interface.<br></br><br></br>
     * Assim, ao enviar a variável para o percorreLista(), acessamos o método abstrato filter() através do parâmetro 'p', o qual tem
     * implementado dentro de si o corpo do método abstrato.<br></br>
     * Basicamente ao associar uma lambda à uma variavel de uma FunctionalInterface, a lambda vira o corpo do método abstrato, então nesse caso está assim:
     * <br></br>
     * 'public boolean filter(String s) {
     *      return s.startsWith("A");
     *  }'
     * **/
    static void main() {
        myPredicate<String> predicate = s -> s.startsWith("A");
        myConsumer<String>  consumer  = s -> System.out.println(s);
        myFunction<String, Integer> function = s -> s.length();
        mySupplier<Integer> supplier  = () -> new ArrayList<>();
        myComparator<Anime> comparator = (a1, a2) -> Integer.compare(a1.getEpisodios(), a2.getEpisodios());

        // methods references à metodos static podem ser feitos quando a lambda usa apenas um método em sua assinatura
        Comparator<Anime> comparatorM_REF = Comparator.comparingInt(Anime::getEpisodios);

        List<String> listaString = new ArrayList<>(Arrays.asList("Abacaxi","Melão","Pera", null ,"Banana", null, null,"Uva","Caju"));
        List<Integer> listaInt = new ArrayList<>(Arrays.asList(11,24,4, null ,6, null, null,131,87));

        listaString.sort(Comparator.nullsFirst(Comparator.comparing(String::valueOf)));
        listaInt.sort(Comparator.nullsFirst(ComparatorInt.porNumero));
        System.out.println(listaInt);

        percorreLista(listaString, s -> s != null, s -> System.out.println(s), s ->  "[NULL]", () -> new ArrayList<>());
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
