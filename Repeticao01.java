public class Repeticao01 {

    public static void main(String[] args) {
        
        int n = 50; 
        
        System.out.println("--- Padrão Repetido (n=" + n + ") ---");

        for (int i = 1; i <= n; i++) {
            
            for (int j = 1; j <= i; j++) {
                
                System.out.print(i + " ");
            }
            
            
            System.out.println();
        }
    }
}
