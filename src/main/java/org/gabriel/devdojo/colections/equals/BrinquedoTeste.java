package org.gabriel.devdojo.colections.equals;

public class BrinquedoTeste {
    public static void main(String[] args) {
        Brinquedo b1 = new Brinquedo("ABC", "Boneca", "1552");
        Brinquedo b2 = new Brinquedo("DEF", "Bicicleta", "7552");
        Brinquedo b3 = new Brinquedo("HIJ", "Carrinho", "1369");
        Brinquedo b4 = new Brinquedo("ABC", "Boneca", "1552");

        System.out.println(b1.equals(b2));
        System.out.println(b1.equals(b3));
        System.out.println(b1.equals(b4));
        System.out.println(b2.equals(b3));
        System.out.println(b1.equals(b4));
    }
}
