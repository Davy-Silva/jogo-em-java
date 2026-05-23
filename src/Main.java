import java.util.Scanner;

public class Main {

    // RESET
    public static final String RESET = "\u001B[0m";

    // CORES
    public static final String VERMELHO = "\u001B[31m";
    public static final String VERDE = "\u001B[32m";
    public static final String AMARELO = "\u001B[33m";
    public static final String AZUL = "\u001B[34m";
    public static final String ROXO = "\u001B[35m";
    public static final String CIANO = "\u001B[36m";
    public static final String BRANCO = "\u001B[37m";

    // NEGRITO
    public static final String NEGRITO = "\u001B[1m";

    public static void main(String[] args) throws Exception {

        Scanner scanner = new Scanner(System.in);

        // ---------------- Variáveis ----------------

        int opcao = 0;
        int maiorPontuacao = 0;
        boolean saiu = false;

        // ---------------- LOOP Principal ----------------

        do {

            // ---------------- MENU ----------------


            System.out.println("");
            System.out.println("");
            System.out.println("");


            System.out.println(ROXO + "╔══════════════════════╗" + RESET);
            System.out.println(ROXO + "║" + RESET + NEGRITO + " JOGO DE ADIVINHAÇÃO  " + RESET + ROXO + "║" + RESET);
            System.out.println(ROXO + "╠══════════════════════╣" + RESET);
            System.out.println(
                    ROXO + "║" + RESET + AZUL + NEGRITO + "         MENU         " + RESET + ROXO + "║" + RESET);
            System.out.println(ROXO + "║                      ║" + RESET);
            System.out.println(ROXO + "║" + RESET + AMARELO + NEGRITO + " { 1 }" + RESET + " - Jogar        " + ROXO
                    + "║" + RESET);
            System.out.println(ROXO + "║" + RESET + AMARELO + NEGRITO + " { 2 }" + RESET + " - Ver regras   " + ROXO
                    + "║" + RESET);
            System.out.println(ROXO + "║" + RESET + AMARELO + NEGRITO + " { 3 }" + RESET + " - Sair         " + ROXO
                    + "║" + RESET);
            System.out.println(ROXO + "║                      ║" + RESET);
            System.out.println(ROXO + "╚══════════════════════╝" + RESET);

            System.out.print(NEGRITO + "Escolha um Número: " + RESET);

            opcao = scanner.nextInt();

            if (opcao == 1) {

                // ---------------- JOGAR ----------------

                System.out.println("");
                System.out.println("");
                System.out.println("");
                System.out.println( NEGRITO + AMARELO + "         BOA SORTE!" + RESET);
                System.out.println("");

                // ---------------- NÍVEL 1 ----------------

                int tentativas = 5;
                int pontos = 100;
                boolean venceuNivel1 = false;
                
                // ----------------- GERAR NÚMERO ALEATÓRIO ----------------
                
                int numeroSecretoNivel1 = 0;
                
                double geradorNumero = Math.random() * 11; // Gerar um número aleatório entre 0 e 10
                
                // serve para descobrir o numero int
                for (int i = 0; i <= 10; i++) {
                    if (geradorNumero >= i && geradorNumero < i + 1) {
                        numeroSecretoNivel1 = i;
                        System.out.println("***dev*** Número secreto do Nível 1 gerado! " + numeroSecretoNivel1);
                    }
                }
                
                // ---------------- LOOP DE TENTATIVAS ----------------
                
                
                
                for (int i = 1; i <= tentativas; i++) {
                    
                    System.out.println(ROXO + "╔════════════════════════════╗" + RESET);
                    System.out.println(ROXO + "║" + RESET + NEGRITO + "          NÍVEL 1           " + RESET + ROXO + "║" + RESET);
                    System.out.println(ROXO + "╠════════════════════════════╣" + RESET);
                    System.out.println(ROXO + "║" + RESET + VERDE + "  Adivinhe o número entre   " + RESET + ROXO + "║" + RESET);
                    System.out.println(ROXO + "║" + RESET + VERDE + "          1 e 10            " + RESET + ROXO + "║" + RESET);
                    System.out.println(ROXO + "╠════════════════════════════╣" + RESET);
                    System.out.println(ROXO + "║" + RESET + VERDE + "      Tentativa " + i + " de " + tentativas + "      " + RESET + ROXO + "║" + RESET);
                    System.out.println(ROXO + "╚════════════════════════════╝" + RESET);
                    System.out.print(NEGRITO + "Digite um Número: " + RESET);
                    
                    int numero = scanner.nextInt();
                    
                    // ---------------- VERIFICAR SE O NÚMERO ESTÁ CORRETO ----------------
                    
                    if (numero == numeroSecretoNivel1) {
                        
                        System.out.println("");
                        System.out.println(VERDE + "╔════════════════════════════╗" + RESET);
                        System.out.println(VERDE + "║" + RESET + NEGRITO + "        PARABÉNS !!!        " + RESET + VERDE + "║" + RESET);
                        System.out.println(VERDE + "╠════════════════════════════╣" + RESET);
                        System.out.println(VERDE + "║" + RESET + AMARELO + "   Você acertou o número!   " + RESET + VERDE + "║" + RESET);
                        System.out.println(VERDE + "╚════════════════════════════╝" + RESET);
                        System.out.println( NEGRITO + "Pressione ENTER para continuar jogando no Nível 2. " + RESET);
                        
                        scanner.nextLine();                
                        scanner.nextLine();
                        
                        venceuNivel1 = true;
                        break;
                        
                    // ---------------- VERIFICAR SE O USUÁRIO QUER SAIR ----------------
                    } else if (numero == 0) {
                        
                        System.out.println("Você saiu da partida.");
                        saiu = true;
                        break;
                        
                    // ---------------- TIRA PONTOS E DÁ DICAS ----------------
                    } else {
                        
                        pontos -= 10;
                        
                        // Dicas
                        if (i != tentativas) {
                            if (numero < numeroSecretoNivel1) {
                                System.out.println("");
                                System.out.println("");
                                System.out.println(VERMELHO + "Número incorreto!" + RESET);
                                System.out.println(AMARELO + "Dica: o número secreto é MAIOR." + RESET);
                            } else {
                                System.out.println("");
                                System.out.println("");
                                System.out.println(VERMELHO + "Número incorreto!" + RESET);
                                System.out.println(AMARELO + "Dica: o número secreto é MENOR." + RESET);
                            }
                        } else {
                            System.out.println("");
                            System.out.println("");
                            System.out.println(VERMELHO + "Infelizmente, você esgotou suas tentativas!" + RESET);
                            System.out.println(VERMELHO + "O número secreto era: " + numeroSecretoNivel1 + RESET);
                        }
                        
                        // Dica extra
                        if (i == 3) {
                            if (numeroSecretoNivel1 % 2 == 0) {
                                System.out.println(CIANO + "Dica especial: o número é PAR." + RESET);
                            } else {
                                System.out.println(CIANO + "Dica especial: o número é ÍMPAR." + RESET);
                            }
                        }
                    }
                    
                }
                
                // ---------------- SAI DA PARTIDA ----------------
                if (saiu) {
                    continue;
                }
                
                
                // ---------------- NÍVEL 2 ----------------
                
                if(venceuNivel1) {

                    tentativas = 10;

                    // ----------------- GERAR NÚMERO ALEATÓRIO ----------------

                    int numeroSecretoNivel2 = 0;
                    
                    geradorNumero = Math.random() * 100; // Gerar um número aleatório entre 0 e 100
                    
                    // serve para descobrir o numero int
                    for (int i = 0; i <= 100; i++) {
                        if (geradorNumero >= i && geradorNumero < i + 1) {
                            numeroSecretoNivel2 = i;
                            System.out.println("***dev*** Número secreto do Nível 2 gerado! " + numeroSecretoNivel2);
                        }
                    }

                    // ---------------- LOOP DE TENTATIVAS ----------------

                    for (int i = 1; i <= tentativas; i++) {
                        
                        System.out.println("");
                        System.out.println("");
                        System.out.println(ROXO + "╔════════════════════════════╗" + RESET);
                        System.out.println(ROXO + "║" + RESET + NEGRITO + "          NÍVEL 2           " + RESET + ROXO + "║" + RESET);
                        System.out.println(ROXO + "╠════════════════════════════╣" + RESET);
                        System.out.println(ROXO + "║" + RESET + VERDE + "   Adivinhe o número entre  " + RESET + ROXO + "║" + RESET);
                        System.out.println(ROXO + "║" + RESET + VERDE + "           1 e 100          " + RESET + ROXO + "║" + RESET);
                        System.out.println(ROXO + "╠════════════════════════════╣" + RESET);
                        System.out.println(ROXO + "║" + RESET + VERDE + "      Tentativa " + i + " de " + tentativas + "     " + RESET + ROXO + "║" + RESET);
                        System.out.println(ROXO + "╚════════════════════════════╝" + RESET);
                        System.out.print(NEGRITO + "Digite um Número: " + RESET);
                        
                        int numero = scanner.nextInt();
                        
                        // ---------------- VERIFICAR SE O NÚMERO ESTÁ CORRETO ----------------
                        
                        if (numero == numeroSecretoNivel2) {
                            
                            System.out.println("");
                            System.out.println(VERDE + "╔════════════════════════════╗" + RESET);
                            System.out.println(VERDE + "║" + RESET + NEGRITO +"        PARABÉNS !!!        "+RESET+VERDE+"║"+RESET);
                            System.out.println(VERDE+"╠════════════════════════════╣"+RESET);
                            System.out.println(VERDE+"║"+RESET+AMARELO+"   Você acertou o número!   "+RESET+VERDE+"║"+RESET);
                            System.out.println(VERDE+"╚════════════════════════════╝"+RESET);
                            break;
                            
                            // Verifica se usuário quer sair da partida
                        } else if (numero == 0) {
                            
                            System.out.println("Você saiu da partida.");
                            break;
                            
                            //
                        } else {
                            
                            // Dicas
                            if (i != tentativas) {
                                if (numero < numeroSecretoNivel2) {
                                    System.out.println("");
                                    System.out.println("");
                                    System.out.println(VERMELHO + "Número incorreto!" + RESET);
                                    System.out.println(AMARELO + "Dica: o número secreto é MAIOR." + RESET);
                                } else {
                                    System.out.println("");
                                    System.out.println("");
                                    System.out.println(VERMELHO + "Número incorreto!" + RESET);
                                    System.out.println(AMARELO + "Dica: o número secreto é MENOR." + RESET);
                                }
                            } else {
                                System.out.println("");
                                System.out.println("");
                                System.out.println(VERMELHO + "Infelizmente, você esgotou suas tentativas!" + RESET);
                                System.out.println(VERMELHO + "O número secreto era: " + numeroSecretoNivel2 + RESET);
                            }
                            
                            // Dica extra
                            if (i == 5) {
                                if (numeroSecretoNivel2 % 2 == 0) {
                                    System.out.println(CIANO + "Dica especial: o número é PAR." + RESET);
                                } else {
                                    System.out.println(CIANO + "Dica especial: o número é ÍMPAR." + RESET);
                                }
                            }
                        }
                    }
                }

            } else if (opcao == 2) {
                
                // ---------------- REGRAS ----------------

                System.out.println("");
                System.out.println("");
                System.out.println("");

                System.out.println(ROXO + "╔════════════════════════════════╗" + RESET);
                System.out.println( ROXO + "║" + RESET + NEGRITO + "             REGRAS             " + RESET + ROXO + "║" + RESET);
                System.out.println(ROXO + "╠════════════════════════════════╣" + RESET);
                System.out.println(ROXO + "║" + RESET + AMARELO + " • Número secreto aleatório.    " + RESET + ROXO + "║" + RESET);
                System.out.println(ROXO + "║" + RESET + AMARELO + " • Tente adivinhar o número.    " + RESET + ROXO + "║" + RESET);
                System.out.println(ROXO + "║" + RESET + AMARELO + " • O jogo dará dicas.           " + RESET + ROXO + "║" + RESET);
                System.out.println(ROXO + "║" + RESET + AMARELO + " • Cada erro perde 10 pontos.   " + RESET + ROXO + "║" + RESET);
                System.out.println(ROXO + "║" + RESET + AMARELO + " • O jogo possui 2 níveis.      " + RESET + ROXO + "║" + RESET);
                System.out.println(ROXO + "╠════════════════════════════════╣" + RESET);
                System.out.println(ROXO + "║" + RESET + CIANO + " Pressione ENTER para voltar.   " + RESET + ROXO + "║" + RESET);
                System.out.println(ROXO + "╚════════════════════════════════╝" + RESET);

                scanner.nextLine();
                scanner.nextLine();

            } else if (opcao == 3) {

                // ---------------- SAIR ----------------

                System.out.println("Nem queria você mesmo!");

            } else {

                // ---------------- OPÇÃO INVÁLIDA ----------------

                System.out.println("Opção inválida! Por favor, escolha uma opção válida.");
            }

        } while (opcao != 3);

        scanner.close();

    }
}
