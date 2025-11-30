package org.college.ap.practice7;
import java.util.Arrays;
import java.util.Scanner;
import java.security.SecureRandom;
  public class Task5 {
       static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        SecureRandom sr = new SecureRandom();

        System.out.println("Enter the size of the square matrix:");
        int n = sc.nextInt();   // Создаеться квадратная матрица

        int[][] array = new int[n][n];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                array[i][j] = sr.nextInt(10); // Заполнение матрицы рандомными числами
            }
        }
        System.out.println("Matrix :");
        print(array);

        int[][] transposed = transpose(array);

        System.out.println("Transposed matrix:");
        print(transposed); // Делаем транспонированую матрицу

        sc.close();
    }
       static void print(int[][] m) {
        for (int[] row : m) {
            for (int x : row) {
                System.out.print(x + " ");
            }
            System.out.println(); // Выводим эту матрицу
        }
    }
       static int[][] transpose(int[][] m) {
        int n = m.length;
         int[][] t = new int[n][n];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                t[j][i] = m[i][j]; // Транспонирование матрицы
            }
        }
        return t;
    }
}


