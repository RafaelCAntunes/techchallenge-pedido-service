package com.techChallenge.domain.pedido;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class ItemPedidoTest {

    @Test
    void deveCalcularSubtotalCorretamente() {
        ItemPedido item = new ItemPedido(1L, "Produto X", 3, new BigDecimal("10.00"));

        BigDecimal subtotal = item.calcularSubtotal();

        assertEquals(new BigDecimal("30.00"), subtotal);
    }

    @Test
    void deveRetornarZeroSeQuantidadeForZero() {
        ItemPedido item = new ItemPedido(1L, "Produto Y", 0, new BigDecimal("15.00"));

        BigDecimal subtotal = item.calcularSubtotal();

        assertEquals(0, subtotal.compareTo(BigDecimal.ZERO));
    }

    @Test
    void deveFuncionarComPrecoDecimal() {
        ItemPedido item = new ItemPedido(1L, "Produto Z", 2, new BigDecimal("5.75"));

        BigDecimal subtotal = item.calcularSubtotal();

        assertEquals(new BigDecimal("11.50"), subtotal);
    }
}
