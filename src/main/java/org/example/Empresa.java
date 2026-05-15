package org.example;

public class Empresa {

    private Cargo organograma;

    public void setOrganograma(Cargo organograma) {
        this.organograma = organograma;
    }

    public String getOrganograma() {
        if (this.organograma == null) {
            throw new NullPointerException("Empresa sem organograma");
        }
        return this.organograma.getEstrutura();
    }
}
