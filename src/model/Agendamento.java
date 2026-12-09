package model;

public class Agendamento {
    private int id;
    private Cliente cliente;
    private Profissional profissional;
    private Servico servico;
    private String dataHora;
    private String status;

    public Agendamento() {
        this.status = "Agendado";
    }

    public Agendamento(Cliente cliente, Profissional profissional, Servico servico, String dataHora) {
        this.cliente = cliente;
        this.profissional = profissional;
        this.servico = servico;
        this.dataHora = dataHora;
        this.status = "Agendado";
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public Cliente getCliente() { return cliente; }
    public void setCliente(Cliente cliente) { this.cliente = cliente; }

    public Profissional getProfissional() { return profissional; }
    public void setProfissional(Profissional profissional) { this.profissional = profissional; }

    public Servico getServico() { return servico; }
    public void setServico(Servico servico) { this.servico = servico; }

    public String getDataHora() { return dataHora; }
    public void setDataHora(String dataHora) { this.dataHora = dataHora; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getDetalhes() {
        return String.format(
            "Agendamento #%d | Cliente: %s | Barbeiro: %s | Serviço: %s (R$ %.2f) | Data/Hora: %s | Status: %s",
            id,
            cliente != null ? cliente.getNome() : "N/A",
            profissional != null ? profissional.getNome() : "N/A",
            servico != null ? servico.getNome() : "N/A",
            servico != null ? servico.getPreco() : 0.0,
            dataHora,
            status
        );
    }
}