package com.techChallenge.infra.external.producao;

import com.techChallenge.interfaces.dto.itemPedido.ItemPedidoProducaoDTO;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.List;

@Getter
@NoArgsConstructor
@AllArgsConstructor
public class ProducaoRequestDTO {
    private Long pedidoId;

    private List<ItemPedidoProducaoDTO> itens;}

