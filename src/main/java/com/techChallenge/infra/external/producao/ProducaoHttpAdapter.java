package com.techChallenge.infra.external.producao;

import com.techChallenge.domain.pedido.Pedido;
import com.techChallenge.domain.pedido.ProducaoServicePort;
import com.techChallenge.interfaces.dto.itemPedido.ItemPedidoProducaoDTO;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class ProducaoHttpAdapter implements ProducaoServicePort {

    private final WebClient webClient;

    public ProducaoHttpAdapter(
            WebClient.Builder webClientBuilder,
            @Value("${services.producao.url}") String producaoUrl) {
        this.webClient = webClientBuilder
                .baseUrl(producaoUrl)
                .build();
    }

    @Override
    public void iniciarProducao(Pedido pedido) {

        List<ItemPedidoProducaoDTO> itensDTO = pedido.getItens().stream()
                .map(item -> new ItemPedidoProducaoDTO(
                        item.getProdutoId(),
                        item.getNomeProduto(),
                        item.getQuantidade()
                ))
                .collect(Collectors.toList());

        ProducaoRequestDTO dto = new ProducaoRequestDTO(pedido.getId(), itensDTO);

        webClient.post()
                .uri("/producao/iniciar")
                .bodyValue(dto)
                .retrieve()
                .toBodilessEntity()
                .subscribe();
    }
}
