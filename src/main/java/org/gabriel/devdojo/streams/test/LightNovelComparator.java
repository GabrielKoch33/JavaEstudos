package org.gabriel.devdojo.streams.test;

import org.gabriel.devdojo.streams.LightNovel;

import java.util.Comparator;

public class LightNovelComparator {
    public static Comparator<LightNovel> POR_TITULO = Comparator.comparing(LightNovel::getTitle);

    public static int compareTo(LightNovel l1, LightNovel l2) {
        return l1.getTitle().compareTo(l2.getTitle());
    }
}
