
import java.util.Arrays;
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite um número divisível por 3:");
        int userInput = scanner.nextInt();

        int[] numbers = new int[userInput];
        int[] numbersX = new int[numbers.length/3];
        int[] numbersY = new int[numbers.length/3];
        int[] numbersZ = new int[numbers.length/3];
        int[] result = new int[numbers.length];

        int numerosFaltando = 3 - userInput % 3; 

        for (int i = 0; i < numbers.length; i++) {

            System.out.println("Digite um número: ");
            int numeroDigitado = scanner.nextInt();
            numbers[i] = numeroDigitado;
            
        }

        if (userInput % 3 == 0) {
            for (int i = 0; i < numbers.length / 3; i++) {  
                numbersX[i] = numbers[i]; 
                numbersY[i] = numbers[i + numbers.length / 3];
                numbersZ[i] = numbers[i + numbers.length / 3 * 2];
                result[i * 3] = numbersX[i];
                result[i * 3 + 1] = numbersY[i];
                result[i * 3 + 2] = numbersZ[i];

            }

        } else {

            System.out.println("O número não é divisivel por três, digite mais " + numerosFaltando + " números" );   
        }

        System.out.println(Arrays.toString(numbers));
        System.out.println(Arrays.toString(result));
        System.out.println(Arrays.toString(numbersX));
        System.out.println(Arrays.toString(numbersY));
        System.out.println(Arrays.toString(numbersZ));
        

        
        





    }
}
