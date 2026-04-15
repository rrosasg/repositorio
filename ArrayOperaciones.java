import java.util.Random;

public class ArrayOperaciones {
    protected int[] numeros = new int[10];

    public void rellenararray() {
        Random rand = new Random();
        for (int i = 0; i < 10; i++) {
            numeros[i] = rand.nextInt(20) + 1;
        }
        System.out.println("Array rellenado con éxito.");
    }
}