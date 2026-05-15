package org.example;

public class Funcionario extends Cargo {

    private int salario;

    public Funcionario(String descricao, int salario) {
        super(descricao);
        this.salario = salario;
    }

    public int getSalario() {
        return salario;
    }

    public void setSalario(int salario) {
        this.salario = salario;
    }

    public String getEstrutura() {
        return "Funcionário: " + this.getDescricao() + " - salário: " + this.salario + "\n";
    }
}
