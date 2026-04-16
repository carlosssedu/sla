public class Humano {

    String nome;
    int idade;
    double peso;

    Humano(String nome, int idade, double peso){
        this.nome = nome;
        this.idade = idade;
        this.peso = peso;
    }

    void comer(){
        System.out.println(this.nome+ " está comendo");
    }
}
