import javax.swing.JOptionPane;

public class GUI {
    public static void main(String[] args){
        String nome = JOptionPane.showInputDialog("Insira seu nome:");
        JOptionPane.showMessageDialog(null, "Salve " + nome);

        int idade = Integer.parseInt( JOptionPane.showInputDialog("Qual sua idade:")); //transforme int em string
        JOptionPane.showMessageDialog(null, "Você tem " + idade + " anos");


        double altura = Double.parseDouble( JOptionPane.showInputDialog("Qual sua altura:")); //transforme double em string
        JOptionPane.showMessageDialog(null, "Você tem " + altura + " cm de altura");
}}
