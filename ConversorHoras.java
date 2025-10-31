import java.util.Scanner;
public class ConversorHoras {
   
    public static int converterHora(int hora24, char[] periodo) {
        
    if (hora24 >= 0 && hora24 <= 11) {
        periodo[0] = 'A';
            
    if (hora24 == 0) {
        return 12;
            
                
    } else {
        return hora24;
    }
    } else {
        periodo[0] = 'P';
            
    if (hora24 == 12) {
        return 12;
            
                
    } else {
        return hora24 - 12;
            
        
    }
  }
}

    public static void exibirHora(int hora12, int minutos, char periodo) {
    String minutosFormatados = String.format("%02d", minutos);
        
    System.out.printf("Hora Convertida: %d:%s %c.M.\n", hora12, minutosFormatados, periodo);
    }
    
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    char continuar;

    do {
        System.out.print("\n--- Conversor de Horas (24h para 12h) ---\n");
            
        System.out.print("Digite a hora (0-23): ");
        int hora = sc.nextInt();

        System.out.print("Digite os minutos (0-59): ");
        int minutos = sc.nextInt();

        char[] periodo = new char[1]; 
            
        int hora12 = converterHora(hora, periodo);
            
        exibirHora(hora12, minutos, periodo[0]);

        System.out.print("\nDeseja converter outra hora? (S/N): ");
        continuar = sc.next().toUpperCase().charAt(0); 

        } while (continuar == 'S');
        
        System.out.println("Programa encerrado.");
        sc.close();
    }
}