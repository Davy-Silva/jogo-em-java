import java.util.Random;
import java.util.Scanner;

public class Jogo {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        int opcao = 0;
        int maiorPontuacao = 0;

        System.out.print("Digite seu nome: ");
        String nome = scanner.nextLine();

        while (opcao != 3) {

            System.out.println("\n===== MENU =====");
            System.out.println("1 - Jogar");
            System.out.println("2 - Ver regras");
            System.out.println("3 - Sair");
            System.out.print("Escolha uma opção: ");

            opcao = scanner.nextInt();

            if (opcao == 1) {

                System.out.println("\nBoa sorte, " + nome + "!");

                // ---------------- NÍVEL 1 ----------------

                int numeroSecreto = random.nextInt(10) + 1;
                int tentativas = 5;
                int pontos = 100;
                boolean venceuNivel1 = false;

                System.out.println("\n===== NÍVEL 1 =====");
                System.out.println("Adivinhe o número entre 1 e 10");

                for (int i = 1; i <= tentativas; i++) {

                    System.out.print("Tentativa " + i + ": ");
                    int numero = scanner.nextInt();

                    if (numero == numeroSecreto) {
                        System.out.println("Parabéns! Você acertou!");
                        venceuNivel1 = true;
                        break;
                    } else {

                        pontos -= 10;

                        if (numero < numeroSecreto) {
                            System.out.println("Dica: o número secreto é MAIOR.");
                        } else {
                            System.out.println("Dica: o número secreto é MENOR.");
                        }

                        // Dica extra
                        if (i == 3) {
                            if (numeroSecreto % 2 == 0) {
                                System.out.println("Dica especial: o número é PAR.");
                            } else {
                                System.out.println("Dica especial: o número é ÍMPAR.");
                            }
                        }
                    }
                }

                if (!venceuNivel1) {
                    System.out.println("Você perdeu!");
                    System.out.println("O número secreto era: " + numeroSecreto);
                    System.out.println("Pontuação final: " + pontos);

                    if (pontos > maiorPontuacao) {
                        maiorPontuacao = pontos;
                    }

                    System.out.println("Maior pontuação: " + maiorPontuacao);

                    continue;
                }

                // ---------------- NÍVEL 2 ----------------

                numeroSecreto = random.nextInt(100) + 1;
                tentativas = 10;
                boolean venceuNivel2 = false;

                System.out.println("\n===== NÍVEL 2 =====");
                System.out.println("Adivinhe o número entre 1 e 100");

                for (int i = 1; i <= tentativas; i++) {

                    System.out.print("Tentativa " + i + ": ");
                    int numero = scanner.nextInt();

                    if (numero == numeroSecreto) {
                        System.out.println("Parabéns! Você venceu o jogo!");
                        venceuNivel2 = true;
                        break;
                    } else {

                        pontos -= 10;

                        if (numero < numeroSecreto) {
                            System.out.println("Dica: o número secreto é MAIOR.");
                        } else {
                            System.out.println("Dica: o número secreto é MENOR.");
                        }

                        // Dica extra
                        if (i == 5) {
                            if (numeroSecreto % 2 == 0) {
                                System.out.println("Dica especial: o número é PAR.");
                            } else {
                                System.out.println("Dica especial: o número é ÍMPAR.");
                            }
                        }
                    }
                }

                if (!venceuNivel2) {
                    System.out.println("Você perdeu no nível 2!");
                    System.out.println("O número secreto era: " + numeroSecreto);
                }

                System.out.println("Você fez " + pontos + " pontos!");

                if (pontos > maiorPontuacao) {
                    maiorPontuacao = pontos;
                }

                System.out.println("Maior pontuação: " + maiorPontuacao);

                // Jogar novamente
                System.out.print("\nDeseja jogar novamente? (S/N): ");
                String resposta = scanner.next();

                if (resposta.equalsIgnoreCase("N")) {
                    opcao = 3;
                }

            } else if (opcao == 2) {

                System.out.println("\n===== REGRAS =====");
                System.out.println("- O computador gera um número secreto.");
                System.out.println("- Você deve tentar adivinhar.");
                System.out.println("- Após errar, o jogo dará dicas.");
                System.out.println("- Cada erro diminui 10 pontos.");
                System.out.println("- Existem 2 níveis.");

            } else if (opcao == 3) {

                System.out.println("Saindo do jogo...");

            } else {

                System.out.println("Opção inválida! tente de novo.");
            }
        }

        scanner.close();
    }
}
