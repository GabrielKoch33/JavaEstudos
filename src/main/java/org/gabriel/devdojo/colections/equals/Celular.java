package org.gabriel.devdojo.colections.equals;

import java.util.Objects;

public class Celular {
    private String nome;
    private Long idSerial;

    public Celular(Long idSerial, String nome) {
        this.idSerial = idSerial;
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Long getIdSerial() {
        return idSerial;
    }

    public void setIdSerial(Long idSerial) {
        this.idSerial = idSerial;
    }

    /**
     * Regras:
     * (Reflexivo, tem que ser igual a ele mesmo).
     * x.equals(x) == true.<br><br>
     * (Simétrico, para dois objetos, a ordem não altera o resultado).
     * x.equals(y) e y.equals(x) == true.<br><br>
     * (Transitivo)
     * para x, y e z, se x.equals(y) e y.equals(z), então z.equals(x).<br><br>
     * (Consistente) o retorno para o mesmo parâmetro não deve mudar independente da quantidade de chamadas<br><br>
     * (nulos)
     * para x.equals(null), o retorno deve ser sempre false.
     * **/
    @Override
    public boolean equals(Object o) {
        if (o == null) return false;

        if (this == o) return true;

        if (this.getClass() != o.getClass()) return false;

        Celular anotherCelular = (Celular) o;
        return Objects.equals(this.getIdSerial(), anotherCelular.getIdSerial());
        // esse método já trata nulls de forma controlada sem lançar exceções
    }

    // Se equals usa, por exemplo, Id, Nome e Marca para validar, hashcode também deve usar os mesmos campos.

    /**
     * x.equals(y) e y.equals(x), então x.hashcode() == y.hashcode();
     * Nem sempre hashcode iguais implicam em equals() true
     * **/
    @Override
    public int hashCode() {
        return idSerial == null ? Objects.hash(idSerial) : 0;
    }
    //a.equals(b) é true, então a.hashCode() == b.hashCode()
}
