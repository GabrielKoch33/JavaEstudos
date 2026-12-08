package org.gabriel.devdojo.colections.equals;

import java.util.Objects;

public class Brinquedo {
    private String marca;
    private String tipo;
    private String serial;

    public Brinquedo(String marca, String tipo, String serial) {
        this.marca = marca;
        this.tipo = tipo;
        this.serial = serial;
    }

    @Override
    public boolean equals(Object o) {
        if (o == this) return true;
        if (o == null || o.getClass() != this.getClass()) return false;
        // Em casos de polimorfismo, getClass devolve o tipo do objeto, não da variável
        Brinquedo toy = (Brinquedo) o;
        return Objects.equals(this.serial, toy.serial) &&
               Objects.equals(this.marca, toy.marca) &&
               Objects.equals(this.tipo, toy.tipo);
    }

    @Override
    public int hashCode() { // compatibilidade nos campos comparados no equals()
        return Objects.hash(serial, marca, tipo);
    }


    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getSerial() {
        return serial;
    }

    public void setSerial(String serial) {
        this.serial = serial;
    }
}
