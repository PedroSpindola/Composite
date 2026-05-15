import org.example.Departamento;
import org.example.Empresa;
import org.example.Funcionario;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class EmpresaTest {

    @Test
    void deveRetornarOrganogramaEmpresa() {
        Departamento departamento1 = new Departamento("Diretoria de Criação");

        Departamento departamento2 = new Departamento("Diretoria de Estrutura");
        Funcionario funcionario21 = new Funcionario("Analista de Composite", 2);
        departamento2.addCargo(funcionario21);

        Departamento departamento3 = new Departamento("Diretoria de Comportamento");
        Funcionario funcionario31 = new Funcionario("Analista de Observer", 3);
        Funcionario funcionario32 = new Funcionario("Analista de State", 4);
        departamento3.addCargo(funcionario31);
        departamento3.addCargo(funcionario32);

        Departamento organograma = new Departamento("Presidência de Projetos");
        organograma.addCargo(departamento1);
        organograma.addCargo(departamento2);
        organograma.addCargo(departamento3);

        Empresa empresa = new Empresa();
        empresa.setOrganograma(organograma);

        assertEquals("Departamento: Presidência de Projetos\n" +
                "Departamento: Diretoria de Criação\n" +
                "Departamento: Diretoria de Estrutura\n" +
                "Funcionário: Analista de Composite - salário: 2\n" +
                "Departamento: Diretoria de Comportamento\n" +
                "Funcionário: Analista de Observer - salário: 3\n" +
                "Funcionário: Analista de State - salário: 4\n", empresa.getOrganograma());
    }

    @Test
    void deveRetornarExcecaoEmpresaSemOrganograma() {
        try {
            Empresa empresa = new Empresa();
            empresa.getOrganograma();
            fail();
        }
        catch (NullPointerException e) {
            assertEquals("Empresa sem organograma", e.getMessage());
        }
    }
}
