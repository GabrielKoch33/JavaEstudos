package org.gabriel.devdojo.colections.equals;

public class teste {
    public static void main(String[] args) {
        Celular e1 = new Celular(21_414L, "Samsung");
        Celular e2 = new Celular(21_421L, "Apple");
        Celular e3 = new Celular(21_414L, "Samsung");
        Celular e4 = e2;
        Celular e5 = null;

        System.out.println(e1.equals(e2));// false
        System.out.println(e1.equals(e3));// false
        System.out.println(e2.equals(e4));// true
        System.out.println(e4.equals(e2));// true
        System.out.println(e1.equals(e5));// false
    }
}
