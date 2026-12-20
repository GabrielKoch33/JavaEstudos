package org.gabriel.devdojo.colections.sort;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ListSort {

    static void main() {
        List<Double> saldos = new ArrayList<>(List.of(1020D, 32424D, 21D, 908D, 54532D));

        // altera a lista original
        Collections.sort(saldos);

        for (Double d : saldos) {
            System.out.println(d);
        }
    }
}
