public class Cliente implements Autenticavel, Fornecedor {
    @Override
    public void Login() {
        System.out.println("Cliente logado!");
    }

    @Override
    public void fornecer() {
        System.out.println("Fornecendo materias...");
    }
}