package com.techChallenge.application.pedido;

import com.techChallenge.domain.pedido.PagamentoStatus;
import com.techChallenge.domain.pedido.Pedido;
import com.techChallenge.domain.pedido.PedidoRepositoryPort;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class AtualizarStatusPagamentoUseCaseTest {

    private PedidoRepositoryPort pedidoRepository;
    private AtualizarStatusPagamentoUseCase useCase;

    @BeforeEach
    void setUp() {
        pedidoRepository = mock(PedidoRepositoryPort.class);
        useCase = new AtualizarStatusPagamentoUseCase(pedidoRepository);
    }

    @Test
    void deveAtualizarStatusDoPagamentoDoPedido() {
        Long pedidoId = 1L;
        PagamentoStatus novoStatus = PagamentoStatus.APROVADO;

        Pedido pedido = mock(Pedido.class);

        when(pedidoRepository.buscarPorId(pedidoId))
                .thenReturn(Optional.of(pedido));

        useCase.executar(pedidoId, novoStatus);

        verify(pedido).atualizarPagamento(novoStatus);
        verify(pedidoRepository).salvar(pedido);
    }

    @Test
    void deveLancarExcecaoQuandoPedidoNaoEncontrado() {
        Long pedidoId = 99L;

        when(pedidoRepository.buscarPorId(pedidoId))
                .thenReturn(Optional.empty());

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> useCase.executar(pedidoId, PagamentoStatus.RECUSADO)
        );

        assertEquals("Pedido não encontrado", exception.getMessage());
        verify(pedidoRepository, never()).salvar(any());
    }
}
