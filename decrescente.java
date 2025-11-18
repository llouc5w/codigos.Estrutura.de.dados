import java.util.Arrays;
import java.util.Collections;

public class decrescente {
    public static void main(String[] args) {
        
        Integer[] numeros = {5, 2, 8, 1, 9};
        Arrays.sort(numeros, Collections.reverseOrder()); 

        
        for (Integer numero : numeros) {
            System.out.print(numero + " "); // 
        }
    }
}
