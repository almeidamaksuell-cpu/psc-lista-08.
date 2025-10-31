import java.util.Scanner;
public class Repeticao02 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int rep;
        System.out.println("Digite a quantidade de repetições desejadas?");
        rep = sc.nextInt();
        
        System.out.println("--- Padrão Repetido (n=" + rep + ") ---");

        for (int i = 1; i <= rep; i++) {
            
            for (int j = 1; j <= i; j++) {
                
                System.out.print(i + " ");
            }
            
            
            System.out.println();
        }
    }
}
