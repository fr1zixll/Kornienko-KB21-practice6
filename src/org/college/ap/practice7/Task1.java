package org.college.ap.practice7;
import java.security.SecureRandom;
import java.util.Arrays;
public class Task1 {
    public static void main(String[]args){
        SecureRandom random = new SecureRandom();

     int[][] array = new int [10][]; // создаем масив с диапазонов в 10 рядков

     for(int i = 0; i < array.length; i++){
         array[i] = new int[i + 1];   // длина рядка увеличивается как пирамида тоесть с 1 становиться 2
     }

     for (int i=0; i < array.length; i++) {
         for (int j = 0; j < array[i].length; j++) {     // заполняется масив с помощью случайных чисел
             array[i][j] = random.nextInt(101);
         }

         System.out.println(Arrays.toString(array[i]));
     }

         for (int i= array.length -1; i >=0;i--){
             System.out.println(Arrays.toString(array[i]));   // масив идет в обратном поряке тоесть из 10 становиться 9
             
     }
    }
}
