import java.util.Scanner;

public class PositivoNegativoZero04 {

    public static char verificaSinal(double numero) {
        
        if (numero > 0) {
            return 'P'; 
        } 
        else {
            return 'N'; 
        }
    }

    public static void main (String[] args) {
        Scanner sc = new Scanner(System.in);
        
        double argumento;
        
        System.out.print("Digite um número: ");
        argumento = sc.nextDouble(); 
        
      
        char resultado = verificaSinal(argumento);
        
        System.out.println("----------------------------------");
        System.out.println("O valor digitado foi: " + argumento);
        System.out.println("O resultado da função é: " + resultado);
        System.out.println("----------------------------------");

        
        sc.close();
    }
}