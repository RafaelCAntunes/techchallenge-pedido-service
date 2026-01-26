package com.techChallenge.application.pedido;

import com.techChallenge.domain.pedido.Pedido;
import com.techChallenge.domain.pedido.PedidoRepositoryPort;
import com.techChallenge.domain.pedido.StatusPedido;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class AtualizarStatusPedidoUseCaseTest {

    private PedidoRepositoryPort pedidoRepository;
    private AtualizarStatusPedidoUseCase useCase;

    @BeforeEach
    void setUp() {
        pedidoRepository = mock(PedidoRepositoryPort.class);
        useCase = new AtualizarStatusPedidoUseCase(pedidoRepository);
    }

    @Test
    void deveAtualizarStatusDoPedido() {
        Long pedidoId = 1L;
        StatusPedido novoStatus = StatusPedido.EM_PREPARO;

        Pedido pedido = mock(Pedido.class);

        when(pedidoRepository.buscarPorId(pedidoId))
                .thenReturn(Optional.of(pedido));

        useCase.executar(pedidoId, novoStatus);

        verify(pedido).setStatus(novoStatus);
        verify(pedidoRepository).salvar(pedido);
    }

    @Test
    void deveLancarExcecaoQuandoPedidoNaoEncontrado() {
        Long pedidoId = 99L;

        when(pedidoRepository.buscarPorId(pedidoId))
                .thenReturn(Optional.empty());

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> useCase.executar(pedidoId, StatusPedido.CANCELADO)
        );

        assertEquals("Pedido não encontrado", exception.getMessage());
        verify(pedidoRepository, never()).salvar(any());
    }
}
