package com.techChallenge.application.pedido;

import com.techChallenge.domain.pedido.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class CheckoutPedidoUseCaseTest {

    private PedidoRepositoryPort pedidoRepository;
    private PagamentoServicePort pagamentoService;
    private CheckoutPedidoUseCase checkoutPedidoUseCase;

    @BeforeEach
    void setUp() {
        pedidoRepository = mock(PedidoRepositoryPort.class);
        pagamentoService = mock(PagamentoServicePort.class);
        checkoutPedidoUseCase = new CheckoutPedidoUseCase(
                pedidoRepository,
                pagamentoService
        );
    }

    @Test
    void deveCriarPedidoSalvarEIniciarPagamento() {

        Long clienteId = 1L;
        List<ItemPedido> itens = List.of(mock(ItemPedido.class));

        Pedido pedidoSalvo = mock(Pedido.class);
        when(pedidoSalvo.getId()).thenReturn(10L);

        when(pedidoRepository.salvar(any(Pedido.class)))
                .thenReturn(pedidoSalvo);

        Long pedidoId = checkoutPedidoUseCase.executar(clienteId, itens);

        assertEquals(10L, pedidoId);

        verify(pedidoRepository, times(1)).salvar(any(Pedido.class));
        verify(pagamentoService, times(1))
                .iniciarPagamento(pedidoSalvo);
    }
}
