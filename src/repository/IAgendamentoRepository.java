package repository;

import java.util.List;
import model.Agendamento;

public interface IAgendamentoRepository {
    void salvar(Agendamento agendamento);
    List<Agendamento> listarTodos();
    boolean existeConflitoHorario(int idProfissional, String dataHora);
}