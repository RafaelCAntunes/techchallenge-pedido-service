package com.techChallenge.infra.external.pagamento;

import com.techChallenge.domain.pedido.Pedido;
import com.techChallenge.domain.pedido.ProducaoServicePort;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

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
        ProducaoRequestDTO dto = new ProducaoRequestDTO(pedido.getId());

        webClient.post()
                .uri("/producao/iniciar")
                .bodyValue(dto)
                .retrieve()
                .toBodilessEntity()
                .subscribe();
    }
}
