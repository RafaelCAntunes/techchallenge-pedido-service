package com.techChallenge.infra.external.pagamento;

import com.techChallenge.domain.pedido.PagamentoServicePort;
import com.techChallenge.domain.pedido.PagamentoStatus;
import com.techChallenge.domain.pedido.Pedido;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

import java.math.BigDecimal;


@Component
public class PagamentoHttpAdapter implements PagamentoServicePort {

    private final WebClient webClient;

    public PagamentoHttpAdapter(
            WebClient.Builder webClientBuilder,
            @Value("${services.pagamento.url}") String pagamentoUrl) {
        this.webClient = webClientBuilder
                .baseUrl(pagamentoUrl)
                .build();
    }

    @Override
    public PagamentoStatus iniciarPagamento(Pedido pedido) {

        BigDecimal valorTotal = calcularValorTotal(pedido);

        PagamentoPedidoDTO dto = new PagamentoPedidoDTO(
                pedido.getId(),
                valorTotal,
                pedido.getClienteId()
        );

        webClient.post()
                .uri("/pagamentos")
                .bodyValue(dto)
                .retrieve()
                .toBodilessEntity()
                .subscribe();

        return PagamentoStatus.AGUARDANDO;
    }

    private BigDecimal calcularValorTotal(Pedido pedido) {
        return pedido.getItens().stream()
                .map(item -> item.getPrecoUnitario()
                        .multiply(BigDecimal.valueOf(item.getQuantidade())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
}