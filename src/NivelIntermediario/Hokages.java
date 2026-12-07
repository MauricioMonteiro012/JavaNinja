package NivelIntermediario;

public class Hokages {

    String nome;
    int idade;
    boolean vivoOuNao;
    String aldeia;
    int missoes;
    double saldoBancario;
    double altura;


    // Criar um construtor com argumentos
    public Hokages(String nome){
        this.nome = nome;

    }

    public Hokages(int idade){
        this.idade = idade;
    }


    // All args constructor = Construtor com todos os argumentos
    public  Hokages(String nome, int idade, boolean vivoOuNao){
        this.nome = nome;
        this.idade = idade;
        this.vivoOuNao = vivoOuNao;
    }

    // No args Constructor
    public Hokages() {
    }

    // Voce consegue criar automaticamente os construtores com o Intellij (All args Constructor)
    public Hokages(String nome, int idade, boolean vivoOuNao, String aldeia, int missoes, double saldoBancario, double altura) {
        this.nome = nome;
        this.idade = idade;
        this.vivoOuNao = vivoOuNao;
        this.aldeia = aldeia;
        this.missoes = missoes;
        this.saldoBancario = saldoBancario;
        this.altura = altura;
    }
}
