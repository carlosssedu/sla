public class Main {
    public static void main(String[] args){
        int x1 = 123;
        int x2 = 321;
        String nome = "Carlos ";
        System.out.printf("Olá " +nome);
        System.out.println("SALVE ");
        System.out.printf("eita " + nome + "eita ");
        int soma = x1 + x2;
        System.out.println("A soma de "+x1 +" Com " +x2 + " é " + soma);
        String x = "Água";
        String y = "Coca";
        String temp;
        System.out.println("esse é o x: "+x +" e esse é o y: "+ y + "e esse é o valor de temp" );
        temp = x;
        x=y;
        y=temp;
        System.out.println("agora esse é o x: "+x +" e esse é o y: "+ y + "e esse é o valor de temp " + temp);

    }
}