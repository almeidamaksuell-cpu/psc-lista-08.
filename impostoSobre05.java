public class impostoSobre05 {
    public static double somaImposto (double taxaImposto, double custo) {
        
    
        double valorImposto = custo * (taxaImposto / 100.0);
        
        double custoTotal = custo + valorImposto;
        
       
        return custoTotal; 
    }

    public static void main(String[] args) {
        
        
        double imposto = 10.0; 
        double precoOriginal = 100.0;

        double precoFinal = somaImposto(imposto, precoOriginal);
        
        System.out.println("--- Cálculo de Imposto ---");
        System.out.println("Custo Original: R$ " + precoOriginal);
        System.out.println("Taxa de Imposto: " + imposto + "%");
        System.out.println("Custo Final (com imposto): R$ " + precoFinal); 
    }
}