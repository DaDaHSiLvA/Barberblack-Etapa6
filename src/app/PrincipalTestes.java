package app;

import model.Agendamento;
import model.Cliente;
import model.Profissional;
import model.Servico;
import repository.AgendamentoMemoriaRepository;
import repository.IAgendamentoRepository;
import service.AgendamentoService;

public class PrincipalTestes {
    public static void main(String[] args) {
        System.out.println("=== INICIANDO TESTES DO SISTEMA BARBERBLACK REFATORADO ===\n");

        // Injeta repositório desacoplado da interface gráfica
        IAgendamentoRepository repositorio = new AgendamentoMemoriaRepository();
        AgendamentoService service = new AgendamentoService(repositorio);

        Cliente cliente1 = new Cliente(1, "João Silva", "(51) 99999-1111", "joao@email.com");
        Cliente cliente2 = new Cliente(2, "Miguel Santos", "(51) 98888-2222", "miguel@email.com");
        Profissional barbeiro1 = new Profissional(1, "Carlos Mendes", "carlos@barberblack.com", "Corte Degradê e Barba");
        Servico servico1 = new Servico(1, "Corte + Barba", "Corte completo com toalha quente", 45, 65.00);

        // Teste 1: Agendamento válido
        System.out.println("[Teste 1] Realizando agendamento válido...");
        Agendamento ag1 = new Agendamento(cliente1, barbeiro1, servico1, "2026-12-15 14:00:00");
        service.realizarAgendamento(ag1);
        System.out.println("-> Sucesso: " + ag1.getDetalhes() + "\n");

        // Teste 2: Tentativa de agendamento no mesmo horário com o mesmo barbeiro (Regra de Negócio)
        System.out.println("[Teste 2] Testando bloqueio de conflito de horário...");
        try {
            Agendamento agConflito = new Agendamento(cliente2, barbeiro1, servico1, "2026-12-15 14:00:00");
            service.realizarAgendamento(agConflito);
            System.out.println("-> FALHA: O sistema permitiu horário duplicado!");
        } catch (IllegalStateException e) {
            System.out.println("-> Sucesso (Bloqueio funcionou): " + e.getMessage() + "\n");
        }

        // Teste 3: Validação de campos obrigatórios (sem serviço)
        System.out.println("[Teste 3] Testando validação de dados obrigatórios...");
        try {
            Agendamento agInvalido = new Agendamento(cliente2, barbeiro1, null, "2026-12-15 15:00:00");
            service.realizarAgendamento(agInvalido);
        } catch (IllegalArgumentException e) {
            System.out.println("-> Sucesso (Validação funcionou): " + e.getMessage() + "\n");
        }

        // Teste 4: Agendamento em novo horário disponível e listagem geral
        System.out.println("[Teste 4] Agendando novo horário disponível e listando agenda...");
        Agendamento ag2 = new Agendamento(cliente2, barbeiro1, servico1, "2026-12-15 15:00:00");
        service.realizarAgendamento(ag2);

        for (Agendamento item : service.buscarTodosAgendamentos()) {
            System.out.println(" - " + item.getDetalhes());
        }

        System.out.println("\n=== TODOS OS TESTES CONCLUÍDOS COM SUCESSO ===");
    }
}
