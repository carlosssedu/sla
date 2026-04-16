import java.util.ArrayList;

public class lista_array2d {
    public static void main(String[] args){
        ArrayList<ArrayList<String>> alimentos = new ArrayList<>();

        ArrayList<String> comida = new ArrayList<String>();
        comida.add("Coxinha");
        comida.add("Pastel");
        comida.add("Bolo");

        ArrayList<String> bebida = new ArrayList<String>();
        bebida.add("Coca");
        bebida.add("Água");
        bebida.add("Café");

        alimentos.add(comida);
        alimentos.add(bebida);

        System.out.println(alimentos.get(1).get(2));
    }
}
