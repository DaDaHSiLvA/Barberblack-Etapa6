package repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import model.Agendamento;
import model.Cliente;
import model.Profissional;
import model.Servico;

public class AgendamentoDAO implements IAgendamentoRepository {

    @Override
    public void salvar(Agendamento agendamento) {
        String sql = "INSERT INTO agendamentos (id_cliente_fk, id_profissional_fk, id_servico_fk, data_hora, status) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, agendamento.getCliente().getId());
            stmt.setInt(2, agendamento.getProfissional().getId());
            stmt.setInt(3, agendamento.getServico().getId());
            stmt.setString(4, agendamento.getDataHora());
            stmt.setString(5, agendamento.getStatus());

            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao salvar agendamento no banco de dados: " + e.getMessage(), e);
        }
    }

    @Override
    public List<Agendamento> listarTodos() {
        List<Agendamento> lista = new ArrayList<>();
        String sql = "SELECT id_agendamento, id_cliente_fk, id_profissional_fk, id_servico_fk, data_hora, status FROM agendamentos";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Cliente c = new Cliente();
                c.setId(rs.getInt("id_cliente_fk"));

                Profissional p = new Profissional();
                p.setId(rs.getInt("id_profissional_fk"));

                Servico s = new Servico();
                s.setId(rs.getInt("id_servico_fk"));

                Agendamento ag = new Agendamento(c, p, s, rs.getString("data_hora"));
                ag.setId(rs.getInt("id_agendamento"));
                ag.setStatus(rs.getString("status"));
                lista.add(ag);
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar agendamentos: " + e.getMessage(), e);
        }
        return lista;
    }

    @Override
    public boolean existeConflitoHorario(int idProfissional, String dataHora) {
        String sql = "SELECT COUNT(*) FROM agendamentos WHERE id_profissional_fk = ? AND data_hora = ? AND status <> 'Cancelado'";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, idProfissional);
            stmt.setString(2, dataHora);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao verificar disponibilidade de horário: " + e.getMessage(), e);
        }
        return false;
    }
}
