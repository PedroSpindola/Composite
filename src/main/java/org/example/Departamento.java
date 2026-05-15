package org.example;

import java.util.ArrayList;
import java.util.List;

public class Departamento extends Cargo {

    private List<Cargo> cargos;

    public Departamento(String descricao) {
        super(descricao);
        this.cargos = new ArrayList<Cargo>();
    }

    public void addCargo(Cargo cargo) {
        this.cargos.add(cargo);
    }

    public String getEstrutura() {
        String saida = "";
        saida = "Departamento: " + this.getDescricao() + "\n";
        for (Cargo cargo : cargos) {
            saida += cargo.getEstrutura();
        }
        return saida;
    }
}
