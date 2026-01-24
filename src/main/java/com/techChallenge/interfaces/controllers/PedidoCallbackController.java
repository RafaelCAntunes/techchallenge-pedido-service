package com.techChallenge.interfaces.controllers;

import com.techChallenge.application.pedido.AtualizarStatusPagamentoUseCase;
import com.techChallenge.application.pedido.ProcessarCallbackPagamentoUseCase;
import com.techChallenge.domain.pedido.PagamentoStatus;
import com.techChallenge.interfaces.dto.pagamento.PagamentoCallbackDTO;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/callback")
public class PedidoCallbackController {

    private final ProcessarCallbackPagamentoUseCase processarCallbackUseCase;

    public PedidoCallbackController(ProcessarCallbackPagamentoUseCase processarCallbackUseCase) {
        this.processarCallbackUseCase = processarCallbackUseCase;
    }

    @PostMapping("/{id}/pagamento")
    public ResponseEntity<Void> receberCallbackPagamento(
            @PathVariable Long id,
            @RequestBody PagamentoCallbackDTO callback) {

        PagamentoStatus status = PagamentoStatus.fromString(callback.getStatus())
                .orElseThrow(() -> new IllegalArgumentException("Status inválido: "
                        + callback.getStatus()));

        processarCallbackUseCase.executar(id, status);


        return ResponseEntity.ok().build();
    }
}
