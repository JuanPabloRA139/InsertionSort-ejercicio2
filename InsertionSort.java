import java.util.Arrays;

public class InsertionSort {
    public void sort(double[] arr) {
        int n = arr.length;
        
        for (int i = 1; i < n; i++) {
            double key = arr[i];  // Guardamos el elemento actual
            int j = i - 1;
            
            // Movemos los elementos mayores que key una posición adelante
            while (j >= 0 && arr[j] > key) {
                arr[j + 1] = arr[j];
                j--;
            }
            
            // Insertamos key en su posición correcta
            arr[j + 1] = key;
        }
        
        System.out.println("Arreglo ordenado con Insertion Sort: ");
        System.out.println(Arrays.toString(arr));
    }
}