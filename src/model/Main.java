package model;

import java.util.Date;

public class Main {
    public static void main(String[] args) {
        // Criando uma especialidade
        Especialidade cardiologia = new Especialidade(1L, "Cardiologia");
        System.out.println("Especialidade criada: " + cardiologia.getNome());

        // Criando uma unidade
        Unidade hospitalCentral = new Unidade(1L, "Hospital Central", "Rua Principal, 123");
        System.out.println("Unidade criada: " + hospitalCentral.getNome());

        // Criando um profissional
        Profissional medico = new Profissional(1L, "Dr. Silva", "CRM12345", 
            "11999999999", "dr.silva@hospital.com", cardiologia, hospitalCentral);
        System.out.println("Profissional criado: " + medico.getNome());

        // Criando um convênio
        Convenio convenio = new Convenio(1L, "Plano Saúde", "Plano Saúde LTDA", 
            "12345678901234", "João Representante", "contato@plano.com", "1188888888", true);
        System.out.println("Convênio criado: " + convenio.getNome());

        // Criando um paciente
        Paciente paciente = new Paciente(1L, "Maria", "maria@email.com", "11977777777", 
            new Date(), "A+", "F", "12345678", "Rua dos Pacientes, 456", "São Paulo", "SP");
        System.out.println("Paciente criado: " + paciente.getNome());

        // Criando um atendimento
        Atendimento atendimento = new Atendimento(1L, new Date(), new Date(), 150.0, 
            "Agendado", "Primeira consulta", medico, convenio, paciente);
        
        // Adicionando o atendimento ao paciente
        paciente.addAtendimento(atendimento);
        
        System.out.println("\nDetalhes do Atendimento:");
        System.out.println("Paciente: " + atendimento.getPaciente().getNome());
        System.out.println("Médico: " + atendimento.getProfissional().getNome());
        System.out.println("Especialidade: " + atendimento.getProfissional().getEspecialidade().getNome());
        System.out.println("Unidade: " + atendimento.getProfissional().getUnidade().getNome());
        System.out.println("Convênio: " + atendimento.getConvenio().getNome());
        System.out.println("Status: " + atendimento.getStatus());
        System.out.println("Valor: R$ " + atendimento.getValor());
    }
}