package com.techChallenge.interfaces.dto.pedido;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
public class PedidoPagamentoDTO {
    private Long pedidoId;
    private BigDecimal valor;
}