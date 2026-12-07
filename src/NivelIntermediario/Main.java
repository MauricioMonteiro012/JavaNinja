package NivelIntermediario;


public class Main {
    public static void main(String[] args) {

        Hokages Hashirama =  new Hokages();
        Hashirama.idade = 45;

        Hokages Tobirama = new Hokages("Tobirama Senju");
        System.out.println(Tobirama.nome);

        Hokages Hiruzem = new Hokages(40);
        System.out.println(Hiruzem.idade);

        Hokages Minato = new Hokages("Minato Namikaze", 32, false);
        System.out.println(Minato.vivoOuNao);

        Hokages Tsunade = new Hokages("Tsunada Senju", 32, true, "Aldeia da Folha", 17, 1543.55, 1.66);


        // Programação Orientada a Objeto - POO
        // 3 Pilares - Herança, Polimorfismo e Encapsulamento

        // HERANÇA - Usar caracteristicas de uma classe mãe em outras classes filhas para assim poupar código e agilizar trabalho.
        // POLIMORFISMO - Criar uma função única que pode ser utilizada em diferentes classes com diferentes caracteristicas.
        // ENCAPSULAMENTO - Capacidade de proteger variaveis e classes para que não  haja vazamento e mantendo assim protegida e encapsulada nossos objetos.



    }
}
