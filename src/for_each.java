import java.util.ArrayList;

public class for_each {
    public static void main(String[] args){

       // String[] animais = {"gato", "cachorro", "rato", "pássaro"};
        ArrayList<String> animais = new ArrayList<String>();
        animais.add ("Gato");
        animais.add ("Cachorro");
        animais.add ("Rato");
        animais.add ("Pássaro");

        for(String i : animais) {
            System.out.println(i);
        }
    }
}
