package com.techChallenge.application.pedido;

import com.techChallenge.domain.pedido.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ProcessarCallbackPagamentoUseCaseTest {

    private PedidoRepositoryPort pedidoRepository;
    private ProducaoServicePort producaoService;
    private ProcessarCallbackPagamentoUseCase useCase;

    @BeforeEach
    void setUp() {
        pedidoRepository = mock(PedidoRepositoryPort.class);
        producaoService = mock(ProducaoServicePort.class);
        useCase = new ProcessarCallbackPagamentoUseCase(
                pedidoRepository,
                producaoService
        );
    }

    @Test
    void deveIniciarProducaoQuandoPagamentoAprovado() {
     
        Long pedidoId = 1L;
        PagamentoStatus status = PagamentoStatus.APROVADO;

        Pedido pedido = mock(Pedido.class);

        when(pedidoRepository.buscarPorId(pedidoId))
                .thenReturn(Optional.of(pedido));


        useCase.executar(pedidoId, status);

       
        verify(producaoService).iniciarProducao(pedido);
        verify(pedido).atualizarPagamento(status);
        verify(pedidoRepository).salvar(pedido);
        verify(pedido, never()).atualizarStatus(any());
    }

    @Test
    void deveCancelarPedidoQuandoPagamentoRecusado() {
     
        Long pedidoId = 2L;
        PagamentoStatus status = PagamentoStatus.RECUSADO;

        Pedido pedido = mock(Pedido.class);

        when(pedidoRepository.buscarPorId(pedidoId))
                .thenReturn(Optional.of(pedido));


        useCase.executar(pedidoId, status);

       
        verify(producaoService, never()).iniciarProducao(any());
        verify(pedido).atualizarStatus(StatusPedido.CANCELADO);
        verify(pedido).atualizarPagamento(status);
        verify(pedidoRepository).salvar(pedido);
    }

    @Test
    void deveApenasAtualizarPagamentoParaOutrosStatus() {
     
        Long pedidoId = 3L;
        PagamentoStatus status = PagamentoStatus.AGUARDANDO;

        Pedido pedido = mock(Pedido.class);

        when(pedidoRepository.buscarPorId(pedidoId))
                .thenReturn(Optional.of(pedido));


        useCase.executar(pedidoId, status);

       
        verify(producaoService, never()).iniciarProducao(any());
        verify(pedido, never()).atualizarStatus(any());
        verify(pedido).atualizarPagamento(status);
        verify(pedidoRepository).salvar(pedido);
    }

    @Test
    void deveLancarExcecaoQuandoPedidoNaoEncontrado() {
     
        Long pedidoId = 99L;

        when(pedidoRepository.buscarPorId(pedidoId))
                .thenReturn(Optional.empty());

  
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> useCase.executar(pedidoId, PagamentoStatus.APROVADO)
        );

        assertEquals(
                "Pedido não encontrado: " + pedidoId,
                exception.getMessage()
        );

        verifyNoInteractions(producaoService);
        verify(pedidoRepository, never()).salvar(any());
    }
}
