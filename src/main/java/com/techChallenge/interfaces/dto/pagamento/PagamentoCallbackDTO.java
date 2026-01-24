package com.techChallenge.interfaces.dto.pagamento;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
@AllArgsConstructor
public class PagamentoCallbackDTO {
    private String pedidoId;
    private String status;
}
