import java.util.Random;

public class Array {
    protected int[] elementos = new int[10];

    public void rellenararray() {
        Random rand = new Random();
        for (int i = 0; i < 10; i++) {
            elementos[i] = rand.nextInt(20) + 1;
        }
        System.out.println("Array rellenado.");
    }
}