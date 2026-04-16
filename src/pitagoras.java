import java.util.Scanner;

public class pitagoras {

    public static void main(String[] args){
        Scanner teclado = new Scanner(System.in);

        System.out.print("insira o valor do cateto x: ");
        double x = teclado.nextDouble();
        System.out.println("O valor do primeiro cateto é: " + x);
        System.out.print("insira o valor do cateto y: ");
        double y = teclado.nextDouble();
        System.out.println("O valor do segundo cateto é: " + y);
        double hipotenusa =  Math.sqrt ((x*x) + (y*y));

        System.out.println("O valor da hipotenusa é: " + hipotenusa);
    }
}
