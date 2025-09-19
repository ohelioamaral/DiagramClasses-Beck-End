package model;

import java.util.Date;

public class Atendimento {
    private Long id;
    private Date data;
    private Date hora;
    private Double valor;
    private String status;
    private String observacoes;
    private Profissional profissional;
    private Convenio convenio;
    private Paciente paciente;

    public Atendimento() {}

    public Atendimento(Long id, Date data, Date hora, Double valor, String status, 
                      String observacoes, Profissional profissional, Convenio convenio,
                      Paciente paciente) {
        this.id = id;
        this.data = data;
        this.hora = hora;
        this.valor = valor;
        this.status = status;
        this.observacoes = observacoes;
        this.profissional = profissional;
        this.convenio = convenio;
        this.paciente = paciente;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Date getData() { return data; }
    public void setData(Date data) { this.data = data; }

    public Date getHora() { return hora; }
    public void setHora(Date hora) { this.hora = hora; }

    public Double getValor() { return valor; }
    public void setValor(Double valor) { this.valor = valor; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getObservacoes() { return observacoes; }
    public void setObservacoes(String observacoes) { this.observacoes = observacoes; }

    public Profissional getProfissional() { return profissional; }
    public void setProfissional(Profissional profissional) { this.profissional = profissional; }

    public Convenio getConvenio() { return convenio; }
    public void setConvenio(Convenio convenio) { this.convenio = convenio; }

    public Paciente getPaciente() { return paciente; }
    public void setPaciente(Paciente paciente) { this.paciente = paciente; }
}