package entities;

public class Clinica {
    // Dados dos pacientes cadastrados no sistema:
    Paciente[] pacientes = {
            new Paciente("42981530722", "Thiago", "Silva Medeiros"),
            new Paciente("10564278951", "Mariana", "Costa Albuquerque"),
            new Paciente("83105426614", "Rodrigo", "Alves Fontes"),
            new Paciente("25739160488", "Beatriz", "Souza Guimarães")
    };

    // Dados dos médicos cadastrados no sistema:
    Medico[] medicos = {
            new Medico("Ana Beatriz Fontes", "Cardiologia", new String[]{"08:00", "09:30", "11:00"}, new boolean[]{true, false, true}),
            new Medico("Carlos Eduardo Moreira", "Ortopedia", new String[]{"08:00", "09:30", "11:00"}, new boolean[]{false, true, true}),
            new Medico("Gabriela Neves Toledo", "Dermatologia", new String[]{"08:00", "09:30", "11:00"}, new boolean[]{true, true, true})
    };

    // variáveis que armazenam o paciente e o medico que estão sendo consultados pelo sistema
    private Paciente pacienteAtual;
    private Medico medicoAtual;

    public Medico getMedicoAtual() {
        return medicoAtual;
    }

    public Paciente getPacienteAtual() {
        return pacienteAtual;
    }

    // Metodo que verifica se o paciente está cadastrado no sistema
    public boolean verificarCadastro(String cpf, String nome, String sobrenomes) {
        boolean temCadastro= false;

        for (Paciente paciente : pacientes) {
            if (cpf.equals(paciente.getCpfPaciente()) && nome.equals(paciente.getNomePaciente()) && sobrenomes.equals(paciente.getSobrenomesPaciente())) {
                pacienteAtual= paciente;
                temCadastro= true;
                break;
            }
        }

        return temCadastro;
    }

    // Metodo de verificação de existencia da especialidade desejada pelo paciente:
    public boolean verificarEspecialidade(String especializacao) {
        boolean temEspecialidade= false;

        for (Medico medico : medicos) {
            if(especializacao.equals(medico.getEspecialidadeMedico())) {
                medicoAtual= medico;
                temEspecialidade= true;
                break;
            }
        }

        return temEspecialidade;
    }
}
