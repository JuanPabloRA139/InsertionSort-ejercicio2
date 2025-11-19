import java.util.Arrays;
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        InsertionSort is = new InsertionSort();

        System.out.print("Ingresa el tamaño de la lista: ");
        int n = sc.nextInt();
        double[] temperaturas = new double[n];

        
        for (int i = 0; i < n; i++) {
            System.out.print("\nIngresa las temperaturas: ");
            temperaturas[i] = sc.nextDouble();
        }

        double[] original = new double[n];
        for (int i = 0; i < n; i++) {
            original[i] = temperaturas[i];
        }
        System.out.println("\n========== RESULTADOS ==========");
        System.out.println("Arreglo original: " + Arrays.toString(original));
        System.out.println();
        is.sort(temperaturas);

        double minima = temperaturas[0];
        double maxima = temperaturas[n - 1];
        double rango = maxima - minima;

        System.out.println("\n========== ESTADÍSTICAS ==========");
        System.out.println("Temperatura mínima: " + minima + "°");
        System.out.println("Temperatura máxima: " + maxima + "°");
        System.out.println("Rango: " + rango + "°");

        System.out.print("\nLas 3 temperaturas más bajas: ");
        System.out.println(temperaturas[0] + "°, " + temperaturas[1] + "°, " + temperaturas[2] + "°");
        System.out.print("Las 3 temperaturas más altas: ");
        System.out.println(temperaturas[n - 3] + "°, " + temperaturas[n - 2] + "°, " + temperaturas[n - 1] + "°");
    }
}