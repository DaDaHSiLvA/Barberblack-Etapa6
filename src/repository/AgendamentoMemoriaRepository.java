package repository;

import java.util.ArrayList;
import java.util.List;
import model.Agendamento;

public class AgendamentoMemoriaRepository implements IAgendamentoRepository {
    private final List<Agendamento> bancoMemoria = new ArrayList<>();
    private int sequenciaId = 1;

    @Override
    public void salvar(Agendamento agendamento) {
        agendamento.setId(sequenciaId++);
        bancoMemoria.add(agendamento);
    }

    @Override
    public List<Agendamento> listarTodos() {
        return new ArrayList<>(bancoMemoria);
    }

    @Override
    public boolean existeConflitoHorario(int idProfissional, String dataHora) {
        for (Agendamento a : bancoMemoria) {
            if (a.getProfissional().getId() == idProfissional
                    && a.getDataHora().equals(dataHora)
                    && !"Cancelado".equalsIgnoreCase(a.getStatus())) {
                return true;
            }
        }
        return false;
    }
}
