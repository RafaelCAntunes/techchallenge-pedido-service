package com.techChallenge.interfaces.dto.itemPedido;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Getter
@NoArgsConstructor
@AllArgsConstructor
public class ItemPedidoProducaoDTO {
    private Long produtoId;
    private String nomeProduto;
    private Integer quantidade;
}