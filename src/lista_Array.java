import java.util.ArrayList;

public class lista_Array {

    public static void main(String[] args){
        ArrayList<String> comida = new ArrayList<String>();
        comida.add("Coxinha");
        comida.add("Pastel");
        comida.add("Bolo");

        // comida.set(0, "Pizza"); // adiciona na lista
        // comida.remove(2); // remove do índice
        // comida.clear(); limpa a lista


        for(int i=0; i<comida.size();i++)
            System.out.println(comida.get(i));

    }
}
