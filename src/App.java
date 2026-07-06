
import java.util.Arrays;

public class App {
    public static void main(String[] args) throws Exception {
        
        int[] numbers = {8, 2, 10, 9, 3, 6, 7, 1, 4, 5};
        int[] numbersX = new int[numbers.length/2];
        int[] numbersY = new int[numbers.length/2];
        int[] result = new int[numbers.length];

        for (int i = 0; i < numbers.length / 2; i++) {
            
            numbersX[i] = numbers[i]; 
            numbersY[i] = numbers[i + numbers.length / 2];
            result[i * 2] = numbersX[i];
            result[i * 2 + 1] = numbersY[i];
        }
        System.out.println(Arrays.toString(numbersX));
        System.out.println(Arrays.toString(numbersY));
        System.out.println(Arrays.toString(result));





    }
}
