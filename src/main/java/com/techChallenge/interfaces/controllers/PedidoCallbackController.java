package com.techChallenge.interfaces.controllers;

import com.techChallenge.application.pedido.AtualizarStatusPagamentoUseCase;
import com.techChallenge.application.pedido.AtualizarStatusPedidoUseCase;
import com.techChallenge.application.pedido.ProcessarCallbackPagamentoUseCase;
import com.techChallenge.domain.pedido.PagamentoStatus;
import com.techChallenge.domain.pedido.StatusPedido;
import com.techChallenge.interfaces.dto.pagamento.PagamentoCallbackDTO;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/callback")
public class PedidoCallbackController {

    private final ProcessarCallbackPagamentoUseCase processarCallbackUseCase;
    private final AtualizarStatusPedidoUseCase atualizarStatusPedidoUseCase;

    public PedidoCallbackController(ProcessarCallbackPagamentoUseCase processarCallbackUseCase, AtualizarStatusPedidoUseCase atualizarStatusPedidoUseCase) {
        this.processarCallbackUseCase = processarCallbackUseCase;
        this.atualizarStatusPedidoUseCase = atualizarStatusPedidoUseCase;
    }

    @PostMapping("/{id}/pagamento")
    public ResponseEntity<Void> receberCallbackPagamento(
            @PathVariable Long id,
            @RequestBody PagamentoStatus pagamentoStatus) {


        processarCallbackUseCase.executar(id, pagamentoStatus);


        return ResponseEntity.ok().build();
    }

    @PostMapping("/{id}/producao")
    public ResponseEntity<Void> receberCallbackProducao(
            @PathVariable Long id,
            @RequestBody StatusPedido statusPedido) {

        atualizarStatusPedidoUseCase.executar(id, statusPedido);

        return ResponseEntity.ok().build();
    }
}
