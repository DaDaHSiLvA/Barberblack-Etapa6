package service;

import java.util.Arrays;
import java.util.Collections;
import model.Agendamento;
import model.Cliente;
import model.Profissional;
import model.Servico;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;
import repository.AgendamentoMemoriaRepository;
import repository.IAgendamentoRepository;

public class AgendamentoServiceTest {

    private AgendamentoService service;
    private Cliente cliente;
    private Profissional barbeiro;
    private Servico corte;
    private Servico barba;

    @Before
    public void setUp() {
        IAgendamentoRepository repoMemoria = new AgendamentoMemoriaRepository();
        service = new AgendamentoService(repoMemoria);
        cliente = new Cliente(1, "João Silva", "(51) 99999-1111", "joao@email.com");
        barbeiro = new Profissional(1, "Carlos Mendes", "carlos@barberblack.com", "Corte e Barba");
        corte = new Servico(1, "Corte Masculino", "Corte social ou degradê", 30, 40.00);
        barba = new Servico(2, "Barba Terapia", "Barba com toalha quente", 20, 30.00);
    }

    @Test
    public void testCalcularValorTotalSemDesconto() {
        double resultado = service.calcularValorTotalServicos(Arrays.asList(corte, barba), false);
        assertEquals(70.00, resultado, 0.001);
    }

    @Test
    public void testCalcularValorTotalComDescontoFidelidade() {
        double resultado = service.calcularValorTotalServicos(Arrays.asList(corte, barba), true);
        assertEquals(63.00, resultado, 0.001);
    }

    @Test
    public void testCalcularValorListaVazia() {
        double resultado = service.calcularValorTotalServicos(Collections.emptyList(), false);
        assertEquals(0.00, resultado, 0.001);
    }

    @Test(expected = IllegalStateException.class)
    public void testBloquearConflitoDeHorario() {
        Agendamento ag1 = new Agendamento(cliente, barbeiro, corte, "2026-12-20 10:00:00");
        Agendamento ag2 = new Agendamento(cliente, barbeiro, barba, "2026-12-20 10:00:00");

        service.realizarAgendamento(ag1);
        service.realizarAgendamento(ag2);
    }
}
