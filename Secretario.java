public class Secretario extends Funcionario {
    @Override
    public void calcSalario() {
        System.out.println("Salário de Secretario.");
    }

    @Override
    public void dizerNome() {
        System.out.println("Olá, sou o Secretario.");
    }
}