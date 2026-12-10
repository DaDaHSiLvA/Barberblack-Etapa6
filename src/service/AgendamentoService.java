package service;

import java.util.List;
import model.Agendamento;
import model.Servico;
import repository.IAgendamentoRepository;

public class AgendamentoService {
    private final IAgendamentoRepository repository;

    public AgendamentoService(IAgendamentoRepository repository) {
        this.repository = repository;
    }

    public void realizarAgendamento(Agendamento agendamento) {
        validarDadosObrigatorios(agendamento);

        boolean horarioOcupado = repository.existeConflitoHorario(
            agendamento.getProfissional().getId(),
            agendamento.getDataHora()
        );

        if (horarioOcupado) {
            throw new IllegalStateException(
                "Conflito de agenda: o profissional " + agendamento.getProfissional().getNome()
                + " já possui atendimento marcado em " + agendamento.getDataHora() + "."
            );
        }

        repository.salvar(agendamento);
    }

    public List<Agendamento> buscarTodosAgendamentos() {
        return repository.listarTodos();
    }

    public double calcularValorTotalServicos(List<Servico> servicos, boolean clienteFidelidade) {
        if (servicos == null || servicos.isEmpty()) {
            return 0.0;
        }
        double total = 0.0;
        for (Servico s : servicos) {
            if (s != null && s.getPreco() > 0) {
                total += s.getPreco();
            }
        }
        // Aplica 10% de desconto para clientes do plano fidelidade
        if (clienteFidelidade) {
            total = total * 0.90;
        }
        return total;
    }

    private void validarDadosObrigatorios(Agendamento agendamento) {
        if (agendamento == null) {
            throw new IllegalArgumentException("O agendamento não pode ser nulo.");
        }
        if (agendamento.getCliente() == null || agendamento.getCliente().getId() <= 0) {
            throw new IllegalArgumentException("Cliente inválido ou não selecionado.");
        }
        if (agendamento.getProfissional() == null || agendamento.getProfissional().getId() <= 0) {
            throw new IllegalArgumentException("Profissional inválido ou não selecionado.");
        }
        if (agendamento.getServico() == null || agendamento.getServico().getId() <= 0) {
            throw new IllegalArgumentException("Serviço inválido ou não selecionado.");
        }
        if (agendamento.getDataHora() == null || agendamento.getDataHora().trim().isEmpty()) {
            throw new IllegalArgumentException("A data e hora do agendamento são obrigatórias.");
        }
    }
}