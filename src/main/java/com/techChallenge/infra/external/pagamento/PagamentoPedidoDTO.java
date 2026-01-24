package com.techChallenge.infra.external.pagamento;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Getter
@NoArgsConstructor
@AllArgsConstructor
public class PagamentoPedidoDTO {
    private Long pedidoId;
    private BigDecimal valor;
    private Long clienteId;
}
