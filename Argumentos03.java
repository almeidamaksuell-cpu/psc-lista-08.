public class Argumentos03 {

    
    public static int somarTresArgumentos(int num1, int num2, int num3) {
        
    return num1 + num2 + num3;
    }

    public static void main(String[] args) {
        
        int valorA = 56;
        int valorB = 28;
        int valorC = 9;
        
        int resultado = somarTresArgumentos(valorA, valorB, valorC);
        
        System.out.println("--- Soma de Três Argumentos ---");
        System.out.println("Primeiro argumento (A): " + valorA);
        System.out.println("Segundo argumento (B):  " + valorB);
        System.out.println("Terceiro argumento (C): " + valorC);
        System.out.println("-----------------------------");
        System.out.println("A soma é: " + resultado);
}
}