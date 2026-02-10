public class Diretor extends Funcionario implements Autenticavel {
    @Override
    public void calcSalario() {
        System.out.println("Salário de Diretor.");
    }

    @Override
    public void Login() {
        System.out.println("Diretor logado!");
    }

    @Override
    public void dizerNome() {
        System.out.println("Olá, sou o Diretor.");
    }
}