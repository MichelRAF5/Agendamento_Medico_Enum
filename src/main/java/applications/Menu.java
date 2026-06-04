package applications;

import entities.Clinica;
import entities.Medico;
import entities.enums.Verificacao;

import java.util.Scanner;

public class Menu {
    Scanner sc = new Scanner(System.in);
    Clinica clinica = new Clinica();

    // Menu para iniciar login ou sair do sistema
    public void menuInicial() {
        char resp;

        do {
            System.out.println(
                    "========================================="+
                            "\nDigite a opção que deseja"+
                            "\n1- Marcar consulta"+
                            "\n2- Sair"+
                            "\n========================================="
            );
            resp= sc.next().charAt(0);

            if (resp=='1') {
                login();
            }
            else if (resp=='2') {
                System.out.println("fechando o programa");
            }
            else
                System.out.println("Digite uma resposta válida!");

        } while (resp!='2');
    }

    // Menu que contem o processo completo de login
    public void login() {
        System.out.println("Digite seu CPF: ");
        sc.nextLine();
        String cpf= sc.nextLine();
        System.out.println("Digite seu nome: ");
        String nome= sc.nextLine();
        System.out.println("Digite seus sobrenomes: ");
        String sobrenomes= sc.nextLine();

        if (!clinica.verificarCadastro(cpf, nome, sobrenomes)) {
            System.out.println(Verificacao.PACIENTE_NAO_ENCONTRADO);
            return;
        }

        System.out.println(Verificacao.PACIENTE_ENCONTRADO);
        menuMarcacao();
    }

    // Menu que contem o processo completo para marcar consultas e exibir a consulta marcada
    public void menuMarcacao() {
        System.out.println("Digite a especialidade do médico que deseja se consultar: ");
        String especialidade= sc.nextLine();

        if (!clinica.verificarEspecialidade(especialidade)) {
            System.out.println(Verificacao.MEDICO_NAO_ENCONTRADO);
            return;
        }

        Medico medico= clinica.getMedicoAtual();
        System.out.println(
                "=========================================\n"+
                        "Digite o número correspondente ao horário você desejaria marcar?\n"+
                        medico.exibirHorarios()
        );
        int horario= sc.nextInt();

        System.out.println(medico.agendarConsulta(horario-1));
    }
}