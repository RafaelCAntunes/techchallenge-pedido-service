package com.techChallenge.domain.pedido;

public enum StatusPedido {
    PRONTO(1),
    EM_PREPARO(2),
    PAGO(3),
    AGUARDANDO_PAGAMENTO(4),
    RECEBIDO(5),
    FINALIZADO(6),
    CANCELADO(7);

    private final int prioridade;

    StatusPedido(int prioridade) {
        this.prioridade = prioridade;
    }

    public int getPrioridade() {
        return prioridade;
    }
}
