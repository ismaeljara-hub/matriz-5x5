import java.util.Scanner;

public class Matriz5x5 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[][] matriz = new int[5][5];
        int suma = 0;

        System.out.println("=== INGRESO DE DATOS PARA LA MATRIZ 5x5 ===");

        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {

                System.out.print("Ingrese el valor para la posición [" + i + "][" + j + "]: ");

                while (!sc.hasNextInt()) { 
                    System.out.print("Error. Ingrese un número válido: ");
                    sc.next();
                }

                matriz[i][j] = sc.nextInt();
                suma += matriz[i][j];
            }
        }

        System.out.println("\n=== MATRIZ INGRESADA ===");

        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                System.out.print(matriz[i][j] + "\t");
            }
            System.out.println();
        }

        double promedio = (double) suma / 25;

        System.out.println("\nSuma total de la matriz: " + suma);
        System.out.println("Promedio de la matriz: " + promedio);

        sc.close();
    }
}