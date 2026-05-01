import java.util.Scanner;

public class UrnaEletronica {

    public static void main(String[] args) {

        // Objeto para ler a entrada do usuário
        Scanner entrada = new Scanner(System.in);
        int opcao = -1;

        // Dados do candidato
        Candidato candidatoA = new Candidato("Candidato A", 10, "Partido A", Cargo.PREFEITO);
        Candidato candidatoB = new Candidato("Candidato B", 20, "Partido B", Cargo.PREFEITO);
        Candidato candidatoC = new Candidato("Candidato C", 30, "Partido C", Cargo.VEREADOR);
        Candidato candidatoD = new Candidato("Candidato D", 40, "Partido D", Cargo.VEREADOR);

        // Dados para votos nulos e brancos
        NulosBrancos nulosBrancos = new NulosBrancos();

        // Loop de votacao
        while (opcao != 0) {

            // Mostra o menu ao usuario
            System.out.println("============================================");
            System.out.println("=       Bem-vindo a Urna Eletronica!       =");
            System.out.println("============================================");
            System.out.println();
            System.out.println("============================================");
            System.out.println("=          Candidatos disponiveis:         =");
            System.out.println("============================================");
            System.out.println();
            System.out.println("Prefeitos:");
            System.out.println("Número: " + candidatoA.getNumero() + " - " + candidatoA.getNome() + " (" + candidatoA.getPartido() + ")");
            System.out.println("Número: " + candidatoB.getNumero() + " - " + candidatoB.getNome() + " (" + candidatoB.getPartido() + ")");
            System.out.println();
            System.out.println("Vereadores:");
            System.out.println("Número: " + candidatoC.getNumero() + " - " + candidatoC.getNome() + " (" + candidatoC.getPartido() + ")");
            System.out.println("Número: " + candidatoD.getNumero() + " - " + candidatoD.getNome() + " (" + candidatoD.getPartido() + ")");
            System.out.println();
            System.out.println("============================================");
            System.out.println("= Digite o cargo para o qual deseja votar: =");
            System.out.println("============================================");
            System.out.println();
            System.out.println("1 - Prefeito");
            System.out.println("2 - Vereador");
            System.out.println("0 - Encerrar");
            System.out.println();

            try {

                // Salva a opcao de voto do eleitor
                opcao = entrada.nextInt();
                entrada.nextLine();

                // Processa o voto de acordo com a opcao escolhida
                switch (opcao) {
                    case 1:
                        votarCargo(entrada, candidatoA, candidatoB, nulosBrancos);
                        break;
                    case 2:
                        votarCargo(entrada, candidatoC, candidatoD, nulosBrancos);
                        break;
                    case 0:
                        System.out.println();
                        System.out.println("Votacao encerrada. Obrigado por participar!");
                        opcao = 0;
                        break;
                    default:
                        System.out.println();
                        System.out.println("Opcao invalida. Por favor, escolha uma opcao valida.");
                        System.out.println("Deseja continuar votando? (1-Sim / 0-Não)");
                        opcao = entrada.nextInt();
                        entrada.nextLine();
                }

            } catch (Exception e) {
                System.out.println();
                System.out.println("Entrada invalida. Por favor, tente novamente.");
                entrada.nextLine();
                System.out.println();
            }

        }

        // Resultado da votacao
        System.out.println();
        System.out.println("============================================");
        System.out.println("=            Apuracao de votos             =");
        System.out.println("============================================");
        System.out.println();
        System.out.println("Prefeitos:");
        System.out.println(candidatoA.getNome() + " (" + candidatoA.getPartido() + ") - Votos: " + candidatoA.getNumeroVotos());
        System.out.println(candidatoB.getNome() + " (" + candidatoB.getPartido() + ") - Votos: " + candidatoB.getNumeroVotos());
        System.out.println();
        System.out.println("Vereadores:");
        System.out.println(candidatoC.getNome() + " (" + candidatoC.getPartido() + ") - Votos: " + candidatoC.getNumeroVotos());
        System.out.println(candidatoD.getNome() + " (" + candidatoD.getPartido() + ") - Votos: " + candidatoD.getNumeroVotos());
        System.out.println();
        System.out.println("Votos em branco: " + nulosBrancos.getVotosBrancos());
        System.out.println("Votos nulos: " + nulosBrancos.getVotosNulos());
        System.out.println();

        entrada.close();
    }

    // Metodo para votar para prefeito ou vereador de acordo com a opcao escolhida pelo eleitor
    public static void votarCargo(Scanner scanner, Candidato candidato1, Candidato candidato2, NulosBrancos nulosBrancos) {
        System.out.println();
        System.out.println("============================================");
        System.out.println("=       Digite o numero do candidato:      =");
        System.out.println("============================================");
        System.out.println();
        System.out.println("0 - Votar em branco");
        System.out.println("Outros - Votar nulo");
        System.out.println();
        int numero = scanner.nextInt();

        System.out.println();
        System.out.println("============================================");
        System.out.println("=        Confirmar? (1-Sim / 2-Não)        =");
        System.out.println("============================================");
        System.out.println();
        int confirmacao = scanner.nextInt();
        scanner.nextLine();

        // Processa o voto de acordo com a confirmacao do eleitor
        if (confirmacao == 1) {
            if (numero == candidato1.getNumero()) {
                candidato1.receberVoto();
                System.out.println();
                System.out.println("============================================");
                System.out.println("=       Voto registrado com sucesso!       =");
                System.out.println("============================================");
                System.out.println();
            } else if (numero == candidato2.getNumero()) {
                candidato2.receberVoto();
                System.out.println();
                System.out.println("============================================");
                System.out.println("=       Voto registrado com sucesso!       =");
                System.out.println("============================================");
                System.out.println();
            } else if (numero == 0) {
                nulosBrancos.receberVotoBranco();
                System.out.println();
                System.out.println("============================================");
                System.out.println("=         Voto em branco registrado        =");
                System.out.println("============================================");
                System.out.println();

            } else {
                nulosBrancos.receberVotoNulo();
                System.out.println();
                System.out.println("============================================");
                System.out.println("=           Voto nulo registrado           =");
                System.out.println("============================================");
                System.out.println();

            }
        }
    }
}