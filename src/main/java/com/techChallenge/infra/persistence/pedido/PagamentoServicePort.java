package com.techChallenge.infra.persistence.pedido;

import com.techChallenge.domain.pedido.Pedido;

public interface PagamentoServicePort {
    void iniciarPagamento(Pedido pedido);
}
