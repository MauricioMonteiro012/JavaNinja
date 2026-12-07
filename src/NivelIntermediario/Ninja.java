package NivelIntermediario;

public class Ninja {

    String nome;
    String aldeia;
    int idade;

    // Metodos gerais! Todos os ninjas vao ter
    public void habilidadeEspecial(){
        System.out.println("Meu nome é " + nome + " e esse é meu ataque especial");
    }

    // Criar um método Publico personalizado

    /*
    * O metodo VOID nao retorna valor nenhum!
     */


    /*
    * O metodo String tem que retornar uma String
     */
    public String EuSouUmNinja(){
        return "Oi, eu sou um ninja!";
    }


    /*
    * Metodo int vai ter que retornar um int
     */
    public int anosParaSeTornarHokage(int idadeMinimaParaSerHokage) {
        return idadeMinimaParaSerHokage - idade;
    }












}
