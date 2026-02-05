import java.io.BufferedReader;
import java.io.FileReader;

public class Main {

    public static void main(String[] args) {

        IStack<Integer> stack = new VectorStack<>();
        PostfixCalculator calculator = new PostfixCalculator(stack);

        try (BufferedReader br = new BufferedReader(new FileReader("datos.txt"))) {

            String line;
            while ((line = br.readLine()) != null) {
                int result = calculator.evaluate(line);
                System.out.println("Expresión: " + line);
                System.out.println("Resultado: " + result);
                System.out.println();
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
