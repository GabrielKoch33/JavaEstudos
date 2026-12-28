package org.gabriel.devdojo.streams.test;

import org.gabriel.devdojo.streams.LightNovel;

import java.util.ArrayList;
import java.util.List;

public class LightNovelTeste {
    static void main() {

        List<LightNovel> lightNovels = new ArrayList<>(List.of(
                new LightNovel("Overlord", 14.90),
                new LightNovel("Fullmetal Alchemist", 22.50),
                new LightNovel("berserk: A Era de Ouro", 35.00),   // minúscula de propósito (testa case-insensitive)
                new LightNovel("No Game No Life", 19.90),
                new LightNovel("A Lenda de Arslan", 18.00),
                new LightNovel("Ás de Espadas", 24.00),             // acento (testa Collator pt-BR vs compareTo)
                new LightNovel("Re:Zero", 21.00),
                new LightNovel("Re:Zero", 21.00),                  // título repetido (testa thenComparingInt no volume)
                new LightNovel("Sword Art Online", 16.50),
                new LightNovel("Mushoku Tensei", 27.90),
                new LightNovel("Solo Leveling", 29.90),
                new LightNovel("Éden das Sombras", 19.50)          // acento no início
        ));

        System.out.println(lightNovels);
        System.out.println("-----------------------------------------------");
        lightNovels.sort(LightNovelComparator.POR_TITULO);
        System.out.println(lightNovels);

        System.out.println("-----------------------------------------------");

        List<String> lessThan20Bucks = new ArrayList<>();
        for (LightNovel l : lightNovels) {
            if (lessThan20Bucks.size() == 3 ) break;

            if (l.getPrice() < 20) {
                String title = l.getTitle();
                lessThan20Bucks.add(title);
            }
        }
        System.out.println(lessThan20Bucks);

    }
}
