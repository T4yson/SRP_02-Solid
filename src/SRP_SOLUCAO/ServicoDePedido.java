package SRP_SOLUCAO;

import SRP_VIOLACAO.Pedido;

// CLASSE DE ORQUESTRAÇÃO: Coordena o fluxo de ponta a ponta
public class ServicoDePedido {
    // Dependências (Idealmente injetadas via Construtor)
    private ValidadorDePedido validador = new ValidadorDePedido();
    private CalculadoraDePedido calculadora = new CalculadoraDePedido();
    private RepositorioDePedido repositorio = new RepositorioDePedido();
    private NotificadorDePedido notificador = new NotificadorDePedido();

    public double processar(Pedido pedido) throws Exception {
        // 1. Validação
        validador.validar(pedido);

        // 2. Cálculo
        double valorFinal = calculadora.calcularValorFinal(pedido);

        // Simulação de pagamento e atualização de status
        pedido.setPago(true);

        // 3. Persistência
        repositorio.salvar(pedido, valorFinal);

        // 4. Notificação
        notificador.notificar(pedido);

        System.out.println("Pedido processado com sucesso!");
        return valorFinal;
    }
}