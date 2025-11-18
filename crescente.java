import java.util.Arrays;

public class crescente {
    public static void main(String[] args) {
        int[] numeros = {5, 2, 8, 1, 9};
        Arrays.sort(numeros); 

        
        for (int numero : numeros) {
            System.out.print(numero + " "); 
        }
    }
}