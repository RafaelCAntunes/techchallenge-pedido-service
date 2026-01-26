package com.techChallenge.application.pedido;

import com.techChallenge.domain.pedido.Pedido;
import com.techChallenge.domain.pedido.PedidoRepositoryPort;
import com.techChallenge.domain.pedido.StatusPedido;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ListarPedidosUseCaseTest {

    private PedidoRepositoryPort pedidoRepository;
    private ListarPedidosUseCase useCase;

    @BeforeEach
    void setUp() {
        pedidoRepository = mock(PedidoRepositoryPort.class);
        useCase = new ListarPedidosUseCase(pedidoRepository);
    }

    @Test
    void deveListarPedidosOrdenadosPorPrioridadeEData() {
        
        Pedido recebidoMaisAntigo = mock(Pedido.class);
        when(recebidoMaisAntigo.getStatus()).thenReturn(StatusPedido.RECEBIDO);
        when(recebidoMaisAntigo.getCriadoEm()).thenReturn(
                LocalDateTime.now().minusMinutes(10)
        );

        Pedido prontoMaisNovo = mock(Pedido.class);
        when(prontoMaisNovo.getStatus()).thenReturn(StatusPedido.PRONTO);
        when(prontoMaisNovo.getCriadoEm()).thenReturn(
                LocalDateTime.now().minusMinutes(5)
        );

        Pedido emPreparoMaisAntigo = mock(Pedido.class);
        when(emPreparoMaisAntigo.getStatus()).thenReturn(StatusPedido.EM_PREPARO);
        when(emPreparoMaisAntigo.getCriadoEm()).thenReturn(
                LocalDateTime.now().minusMinutes(20)
        );

        when(pedidoRepository.listarPedidosNaoFinalizados())
                .thenReturn(List.of(
                        recebidoMaisAntigo,
                        prontoMaisNovo,
                        emPreparoMaisAntigo
                ));

        
        List<Pedido> resultado = useCase.executar();


        assertEquals(3, resultado.size());
        assertSame(prontoMaisNovo, resultado.get(0));       // PRONTO
        assertSame(emPreparoMaisAntigo, resultado.get(1));  // EM_PREPARO
        assertSame(recebidoMaisAntigo, resultado.get(2));   // RECEBIDO
    }

    @Test
    void deveOrdenarPorDataQuandoStatusForIgual() {
        
        Pedido maisAntigo = mock(Pedido.class);
        when(maisAntigo.getStatus()).thenReturn(StatusPedido.EM_PREPARO);
        when(maisAntigo.getCriadoEm()).thenReturn(
                LocalDateTime.now().minusMinutes(30)
        );

        Pedido maisNovo = mock(Pedido.class);
        when(maisNovo.getStatus()).thenReturn(StatusPedido.EM_PREPARO);
        when(maisNovo.getCriadoEm()).thenReturn(
                LocalDateTime.now().minusMinutes(5)
        );

        when(pedidoRepository.listarPedidosNaoFinalizados())
                .thenReturn(List.of(maisNovo, maisAntigo));

        
        List<Pedido> resultado = useCase.executar();


        assertSame(maisAntigo, resultado.get(0));
        assertSame(maisNovo, resultado.get(1));
    }
}
