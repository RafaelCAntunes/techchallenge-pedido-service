package com.techChallenge.application.pedido;

import com.techChallenge.domain.pedido.*;

import java.util.List;

public class CheckoutPedidoUseCase {

    private final PedidoRepositoryPort pedidoRepository;
    private final PagamentoServicePort pagamentoClient;

    public CheckoutPedidoUseCase(PedidoRepositoryPort pedidoRepository, PagamentoServicePort pagamentoClient) {
        this.pedidoRepository = pedidoRepository;
        this.pagamentoClient = pagamentoClient;
    }

    public Long executar(Long clienteId, List<ItemPedido> itens) {
        Pedido pedido = new Pedido(clienteId,itens);
        pedido = pedidoRepository.salvar(pedido);
        pagamentoClient.iniciarPagamento(pedido);
        return pedido.getId();
    }
}
