package com.techChallenge.application.pedido;

import com.techChallenge.domain.pedido.*;

public class ProcessarCallbackPagamentoUseCase {
    private final PedidoRepositoryPort pedidoRepository;
    private final ProducaoServicePort producaoService;

    public ProcessarCallbackPagamentoUseCase(
            PedidoRepositoryPort pedidoRepository,
            ProducaoServicePort producaoService) {
        this.pedidoRepository = pedidoRepository;
        this.producaoService = producaoService;
    }

    public void executar(Long pedidoId, PagamentoStatus novoStatus) {

        Pedido pedido = pedidoRepository.buscarPorId(pedidoId)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Pedido não encontrado: " + pedidoId));

        // Se pagamento foi aprovado, iniciar produção, se foi recusado atualiza status para cancelado
        if (novoStatus == PagamentoStatus.APROVADO) {
            producaoService.iniciarProducao(pedido);
        }else if( novoStatus == PagamentoStatus.RECUSADO){
            pedido.atualizarStatus(StatusPedido.CANCELADO);
        }

        pedido.atualizarPagamento(novoStatus);
        pedidoRepository.salvar(pedido);





    }
}
