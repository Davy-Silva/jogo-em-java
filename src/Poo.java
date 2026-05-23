
// Programação Orientada a Objetos (Poo) é um paradigma de programação que utiliza "objetos" para modelar dados e comportamentos. Em Java, tudo é orientado a objetos
// Todo arquivo Java deve conter uma classe pública com o mesmo nome do arquivo. O método main é o ponto de entrada do programa, onde a execução começa.

public class Poo {

    // O Método Construtor Main é especial, é o ponto de entrada do programa. Ele é chamado automaticamente quando o programa é executado.
    public static void main(String[] args) {

        // Instancia da classe Carro
        Carro meuCarro = new Carro("Sedan"); // Cria um objeto da classe Carro, o construtor é chamado automaticamente

        meuCarro.acelerar(); // Chama o método acelerar do objeto meuCarro, que imprime "O Sedan está acelerando!"
    }
}


// Atributos (variáveis) e Métodos (funções) são os componentes principais de uma classe.
// Construtor é o método especial usado para criar objetos a partir de uma classe. Eles sempre são executados quando um objeto é criado


class Carro {
    String modelo; // Atributo da classe Carro, do tipo String, para armazenar o modelo do carro

    // Método construtor da classe Carro. Ele é chamado automaticamente quando um objeto da classe Carro é criado.
    public Carro(String modelo) {
        this.modelo = modelo; // A palavra-chave "this" é usada para referenciar o atributo "modelo" da classe, diferenciando-o do parâmetro "modelo" do construtor.
        System.out.println("Carro criado!");
    }

    // Void é um tipo de retorno que indica que o método não retorna nenhum valor. Pode ser String, int, boolean, etc. se o método retornar um valor.
    public void acelerar() { // Método da classe Carro, que representa a ação de acelerar o carro
        System.out.println("O " + modelo + " está acelerando!");
    }
}
