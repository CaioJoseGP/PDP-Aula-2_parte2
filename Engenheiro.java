public class Engenheiro extends Funcionario implements Departamento {
    @Override
    public void calcSalario() {
        System.out.println("Salário de Engenheiro.");
    }

    @Override
    public void comissao() {
        System.out.println("Comissão de Engenheiro.");
    }

    @Override
    public void dizerNome() {
        System.out.println("Olá, sou o Engenheiro.");
    }

    @Override
    public void dizerDepartamento() {
        System.out.println("Faço parte do Departamento de Tecnologia.");
    }
}
