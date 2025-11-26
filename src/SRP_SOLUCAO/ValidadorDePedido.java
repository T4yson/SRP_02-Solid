package SRP_SOLUCAO;

import SRP_VIOLACAO.Pedido;

// 1. RESPONSABILIDADE: Validação de Disponibilidade
class ValidadorDePedido {
    public boolean validar(Pedido pedido) throws Exception {
        if (pedido.getQuantidadeItens() > 100) {
            throw new Exception("Estoque insuficiente para a quantidade solicitada.");
        }
        System.out.println("-> Validação de estoque OK.");
        return true;
    }
}

// 2. RESPONSABILIDADE: Cálculo de Domínio
class CalculadoraDePedido {
    public double calcularValorFinal(Pedido pedido) {
        double frete = 0.0;
        if (pedido.getValorTotal() < 500.00) {
            frete = 50.00;
        } else {
            frete = 0.0;
        }
        double impostos = pedido.getValorTotal() * 0.15;
        double valorFinal = pedido.getValorTotal() + frete + impostos;
        System.out.println("-> Cálculo finalizado (Frete: R$" + frete + ", Impostos: R$" + impostos + ").");
        return valorFinal;
    }
}

// 3. RESPONSABILIDADE: Persistência de Dados
class RepositorioDePedido {
    public void salvar(Pedido pedido, double valorFinal) {
        // Lógica de DB
        System.out.println("-> Pedido " + pedido.getId() + " salvo no BD (Valor: R$" + valorFinal + ").");
    }
}

// 4. RESPONSABILIDADE: Notificação Externa
class NotificadorDePedido {
    public void notificar(Pedido pedido) {
        // Lógica de integração de E-mail/Logística
        System.out.println("-> Email de confirmação enviado para: " + pedido.getEmailCliente());
    }
}