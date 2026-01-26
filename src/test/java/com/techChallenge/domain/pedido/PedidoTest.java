package com.techChallenge.domain.pedido;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class PedidoTest {

    @Test
    void deveCriarPedidoComStatusInicialCorreto() {
        Pedido pedido = new Pedido(1L, List.of());

        assertEquals(StatusPedido.RECEBIDO, pedido.getStatus());
        assertEquals(PagamentoStatus.AGUARDANDO, pedido.getPagamentoStatus());
        assertNotNull(pedido.getCriadoEm());
    }

    @Test
    void deveCalcularValorTotalComoZeroQuandoNaoHaItens() {
        Pedido pedido = new Pedido(1L, List.of());

        assertEquals(BigDecimal.ZERO, pedido.calcularValorTotal());
    }

    @Test
    void deveCalcularValorTotalSomandoSubtotaisDosItens() {
        ItemPedido item1 = mockItem(new BigDecimal("10.00"));
        ItemPedido item2 = mockItem(new BigDecimal("5.50"));

        Pedido pedido = new Pedido(1L, List.of(item1, item2));

        assertEquals(
                new BigDecimal("15.50"),
                pedido.calcularValorTotal()
        );
    }

    private ItemPedido mockItem(BigDecimal valor) {
        return new ItemPedido() {
            @Override
            public BigDecimal calcularSubtotal() {
                return valor;
            }
        };
    }
}
