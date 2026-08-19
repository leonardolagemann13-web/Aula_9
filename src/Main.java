import controllers.Sistema;

public class Main {
    public static void main(String[] args) {
        Sistema sistema = new Sistema();

        // Controle para atender vários clientes sem precisar reiniciar o sistema
        String novoCliente = "s";
        while (novoCliente.equalsIgnoreCase("s")){
            sistema.processoCompra();
            System.out.println("Deseja atender um novo cliente (S/N): ");
            novoCliente = sistema.getScanner().nextLine();
        }
        sistema.fechamentoDia();
        System.out.println("Obrigado por deixar a minha empresa + rica $$$");
    }
}