package entities;

public class Paciente {
    private String cpfPaciente;
    private String nomePaciente;
    private String sobrenomesPaciente;

    public Paciente(String cpfPaciente, String nomePaciente, String sobrenomesPaciente) {
        this.cpfPaciente = cpfPaciente;
        this.nomePaciente = nomePaciente;
        this.sobrenomesPaciente = sobrenomesPaciente;
    }

    public String getCpfPaciente() {
        return cpfPaciente;
    }

    public String getNomePaciente() {
        return nomePaciente;
    }

    public String getSobrenomesPaciente() {
        return sobrenomesPaciente;
    }
}
