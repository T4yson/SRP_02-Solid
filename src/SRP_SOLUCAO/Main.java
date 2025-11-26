package SRP_SOLUCAO;

import SRP_VIOLACAO.Pedido;

public class Main {
    public static void main(String[] args) {
        ServicoDePedido servico = new ServicoDePedido();
        Pedido pedido1 = new Pedido("PED-123", 600.00, 5, "cliente@email.com");
        Pedido pedido2 = new Pedido("PED-456", 100.00, 150, "cliente2@email.com"); // Vai falhar na validação

        try {
            double total1 = servico.processar(pedido1);
            System.out.println("Resultado final PED-123: Total: R$" + total1 + "\n");
        } catch (Exception e) {
            System.out.println("Erro ao processar PED-123: " + e.getMessage() + "\n");
        }

        try {
            double total2 = servico.processar(pedido2);
            System.out.println("Resultado final PED-456: Total: R$" + total2);
        } catch (Exception e) {
            System.out.println("Erro ao processar PED-456: " + e.getMessage());
        }
    }
}