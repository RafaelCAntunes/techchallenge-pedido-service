package com.techChallenge.application.pedido;

import com.techChallenge.domain.pedido.PagamentoStatus;
import com.techChallenge.domain.pedido.Pedido;
import com.techChallenge.domain.pedido.PedidoRepositoryPort;
import com.techChallenge.domain.pedido.ProducaoServicePort;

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

        pedido.atualizarPagamento(novoStatus);
        pedidoRepository.salvar(pedido);


        // Se pagamento foi aprovado, iniciar produção
        if (novoStatus == PagamentoStatus.APROVADO) {
            producaoService.iniciarProducao(pedido);
        }
    }
}
