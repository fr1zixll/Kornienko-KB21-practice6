package org.college.ap.practice5;
import java.security.SecureRandom;
public class Exercise1 {
    public static void main(String[] args) {
        SecureRandom random = new SecureRandom();
        int[] a = {random.nextInt(101), random.nextInt(101), random.nextInt(101), random.nextInt(101), random.nextInt(101), random.nextInt(101), random.nextInt(101), random.nextInt(101), random.nextInt(101), random.nextInt(101), random.nextInt(101), random.nextInt(101)};

        int pair = 0;
        int unpair = 0;

        for (int number : a) {
            if (number % 2 == 0) {
                pair++;
            } else {
                unpair++;
            }

        }
        System.out.println("Array: ");
        for(int x :a ){
            System.out.println(x+"");
        }
        System.out.println(" Quantity pair: "+pair);
        System.out.println(" Quantity unpair: "+unpair);
    }
}
