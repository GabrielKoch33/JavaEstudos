package org.gabriel.devdojo.streams.testeComStreams;

import org.gabriel.devdojo.streams.LightNovel;
import org.gabriel.devdojo.streams.test.LightNovelComparator;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class testeComStreams {
    // ações intermediárias = retornar um stream para encadeamento
    // ações finais = finalizam o stream e retornam outro tipo de dado
    // Listas trabalham com elementos no espaço físico, stream com elementos no tempo (sob demanda, pipeline)
    static void main() {
        List<LightNovel> lightNovels = new ArrayList<>(List.of(
                new LightNovel("Overlord", 14.90),
                new LightNovel("Ás de Espadas", 24.00),
                new LightNovel("Fullmetal Alchemist", 22.50),
                new LightNovel("berserk: A Era de Ouro", 35.00),
                new LightNovel("No Game No Life", 19.90),
                new LightNovel("Solo Leveling", 29.90),
                new LightNovel("A Lenda de Arslan", 18.00),
                new LightNovel("Ás de Espadas", 24.00),
                new LightNovel("Re:Zero", 21.00),
                new LightNovel("Overlord", 14.90),
                new LightNovel("Overlord", 14.90),
                new LightNovel("Sword Art Online", 16.50),
                new LightNovel("Éden das Sombras", 19.50),
                new LightNovel("Overlord", 14.90),
                new LightNovel("Mushoku Tensei", 27.90),
                new LightNovel("Solo Leveling", 29.90),
                new LightNovel("Ás de Espadas", 24.00),
                new LightNovel("Éden das Sombras", 19.50)
        ));

        List<String> titlesLessThan20price = lightNovels.stream()
                .sorted(LightNovelComparator.POR_TITULO)       // ordena (usa o comparable da classe ou um comparator personalizado)
                .filter(ln -> ln.getPrice() <= 20) // faz um where e reduz a quantidade de elementos para serem utilizados a seguir
                .limit(3)                            // reduz o stream anterior à apenas 3 elementos
                .map(LightNovel::getTitle)                     // para todos os elementos que sobraram, executa essa ação sobre eles
                .toList();                                     // encerra a stream devolvendo uma list<String>
        System.out.println(titlesLessThan20price);

        // evite usar streams para apenas percorrer e printar, as próprias coleções já possuem um forEach
        // lightNovels.stream().forEach(System.out::println);
        // lightNovels.forEach(System.out::println);

        long CountPriceLessThan20 = lightNovels.stream()
                .filter(ln -> ln.getPrice() <= 20)
                .count();

        System.out.println(CountPriceLessThan20);

        long distincts = lightNovels.stream()
                .distinct() // precisa de equals() e hashcode() sobrescritos para funcionar
                .filter(ln -> ln.getPrice() <= 20)
                .count();

        System.out.println(distincts);

        boolean existsPriceGreaterThan = lightNovels.stream()
                .distinct()
                .anyMatch(ln -> ln.getPrice() >= 50); // valida a existência

        System.out.println(existsPriceGreaterThan);

        Optional<LightNovel> whichLightNovelPriceGreaterThan = lightNovels.stream()
                .distinct()
                .filter(ln -> ln.getTitle().contains("Solo"))
                .findFirst(); // (findAny) retorna um optional com a possível existência de um objeto

        boolean todosPrecoMaiorQue = lightNovels.stream()
                .distinct()
                .allMatch(ln -> ln.getPrice() >= 12); // retorna true caso TODOS os valores cumpram a condição

        System.out.println(todosPrecoMaiorQue);

        System.out.println(whichLightNovelPriceGreaterThan);


    }
}
