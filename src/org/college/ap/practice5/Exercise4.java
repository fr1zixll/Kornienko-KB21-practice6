package org.college.ap.practice5;

public class Exercise4 {
    public static void main(String[] args){

        int count = 0;
        int Degree = 0;

        System.out.println("Sinus from 0 to 90 degrees:");

        for(int degree=0; degree <=90; degree++){

            double radians=Math.toRadians(degree);
            double sinus=Math.sin(radians);

            System.out.printf("  sin" +Degree++ +"=%.4f" , sinus );

            count++;
            if (count == 10){
                System.out.println();
                count = 0;
            }
        }
    }
}
