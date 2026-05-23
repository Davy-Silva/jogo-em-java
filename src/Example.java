import java.util.ArrayList;

public class Example {
    public static void main(String[] args) {

// Tipos de Dados Primitivos

    int n = 10;
    float f = 10.5f;
    char c = 'a';
    String s = "Hello"; // String é uma classe, não um tipo primitivo. guarda dados + métodos/funções. => s.length();
    boolean b = true;

// Condições no Java (Estruturas de Decisão) 

    // if else

    if ( b ) {
        System.out.println("b é verdadeiro");
    } else {
        System.out.println("b é falso");
    }

    // Operador ternário

    String resultado = (b) ? "b é verdadeiro" : "b é falso";
    System.out.println(resultado);

    // switch case

    int numero = 2;
    switch (numero) {
        case 1:
            System.out.println("Número é 1");
            break;
        case 2:
            System.out.println("Número é 2");
            break;
        default:
            System.out.println("Número é diferente de 1 e 2");
    }

// Estruturas de Repetição
    // for → usado quando você sabe quantas vezes vai repetir.
    
    for (int i = 0; i < 5; i++) {
        System.out.println("Valor de i: " + i);
    }

    // while → usado quando não sabe exatamente quantas vezes.

    int contador = 0;
    while (contador <= 5) {
        System.out.println("Contador: " + contador);
        contador++;
    }

// Vetores (arrays)

    // index       0  1  2  3  4
    int[] vetor = {1, 2, 3, 4, 5}; // vetor de inteiros com 5 posições (tamanho fixo)
    System.out.println(vetor[0]); // Imprime o primeiro elemento do vetor (1)
    
    int[] vetor2 = new int[5]; // Cria um vetor de inteiros com 5 posições, todas inicializadas com 0\\

    // Array List (lista dinâmica)

    ArrayList<String> lista = new ArrayList<>(); // Cria uma lista dinâmica de Strings
    lista.add("Hello"); // Adiciona "Hello" à lista
    lista.add("World"); // Adiciona "World" à lista
    lista.remove("Hello"); // Remove "Hello" da lista
    System.out.println(lista.get(0)); // Imprime o primeiro elemento da lista ("World")


// Casting (conversão de tipos)

    int inteiro = 10;
    float flutuante = (float) inteiro; // Converte o inteiro para float

    String numeroString = "123";
    int numeroInteiro = Integer.parseInt(numeroString); // Converte a String para inteiro



    }
}

