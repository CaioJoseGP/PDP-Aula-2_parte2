public class Gerente extends Funcionario implements Autenticavel, Departamento {
    @Override
    public void calcSalario() {
        System.out.println("Salário de Gerente.");
    }

    @Override
    public void Login() {
        System.out.println("Gerente logado!");
    }

    @Override
    public void dizerNome() {
        System.out.println("Olá, sou o Gerente.");
    }

    @Override
    public void dizerDepartamento() {
        System.out.println("Pertenço ao Departamento Financeiro.");
    }
}