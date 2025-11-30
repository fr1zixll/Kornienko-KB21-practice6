package org.college.ap.practice7;

import java.security.SecureRandom;
import java.lang.Math;
import java.util.Arrays;
public class Task2 {
    static void main(String[] args) {

        SecureRandom srandom = new SecureRandom();

        int row = 8;
        int column = 8;
        double[][] array= new double[row][column];

        System.out.println("Array");
        for (int i=0; i<row; i++){
            for (int j=0; j< column; j++){
                array[i][j] = srandom.nextDouble(101);
            }
            System.out.println(Arrays.toString(array[i]));
        }
        System.out.println("Corrected arrays ");
        for(int i=0; i<row; i++){

        for(int j =0; j<column; j++) {

            if(i%2 == 1 || j%2==1){
                array[i][j]= Math.sqrt(array[i][j]);
            }
        }
            System.out.println(Arrays.toString(array[i]));
        }
    }
}
