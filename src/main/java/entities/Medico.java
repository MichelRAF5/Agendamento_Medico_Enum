package entities;

import entities.enums.Verificacao;

public class Medico {
    public String nomeMedico;
    public String especialidadeMedico;
    public String[] horarioMedico;
    public boolean[] disponibilidadeMedico;

    public Medico(String nomeMedico, String especialidadeMedico, String[] horarioMedico, boolean[] disponibilidadeMedico) {
        this.nomeMedico = nomeMedico;
        this.especialidadeMedico = especialidadeMedico;
        this.horarioMedico = horarioMedico;
        this.disponibilidadeMedico = disponibilidadeMedico;
    }

    public String getEspecialidadeMedico() {
        return especialidadeMedico;
    }

    // Metodo de exibição do médico e dos horarios disponíveis:
    public String exibirHorarios() {
        String dadosMedico=
                "Nome do(a) profissional: "+nomeMedico+
                        "\nEspecialidade: "+especialidadeMedico+
                        "\nHorários disponíveis: \n";

        String horariosDisponiveis= "";

        for (int i = 0; i < horarioMedico.length; i++) {
            if (disponibilidadeMedico[i]) {
                horariosDisponiveis+= String.format(i+1+"- "+horarioMedico[i]+"\n");
            }
        }

        if (horariosDisponiveis.equals("")) {
            horariosDisponiveis= "Não há horarios disponíveis para este médico";
        }

        return dadosMedico + horariosDisponiveis;
    }

    // Metodo para marcar consultas e alterar a disponibilidade do medico:
    public String agendarConsulta(int indiceHorario) {
        if (indiceHorario >= 0 && indiceHorario < disponibilidadeMedico.length && disponibilidadeMedico[indiceHorario]) {
            disponibilidadeMedico[indiceHorario]= false;
            return String.format(
                    "========================================="+
                            "\n" + Verificacao.CONSULTA_AGENDADA +
                            "\nNome do profissional: "+nomeMedico+
                            "\nEspecialidade: "+especialidadeMedico+
                            "\nHorário: "+horarioMedico[indiceHorario]
            );
        }
        else
            return "Não foi possível agendar sua consulta";
    }
}
