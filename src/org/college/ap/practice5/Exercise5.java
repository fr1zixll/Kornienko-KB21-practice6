package org.college.ap.practice5;

import java.security.SecureRandom;
import java.util.Scanner;

public class Exercise5 {
    public static void main(String[] args){

        SecureRandom srandom = new SecureRandom();
        Scanner scanner = new Scanner(System.in);

        System.out.println("Write the size of the array");
        int size = scanner.nextInt();
        int[] a = new int[size];

        System.out.println("Your array:");
        for (int i =0; i<a.length; i++){
            a[i] = srandom.nextInt(101);
            System.out.println(a[i]);
        }

        System.out.println("In what order should I check the array? (ascending / descending)");
        String user_choose = scanner.next();

        scanner.nextLine();

        boolean increasing = true;
        boolean descreasing = true;

        for(int i =0; i<a.length -1; i++){

            if(user_choose.equals("ascending")){

                if(a[i]>a[i+1]){
                    increasing = false;
                }
                else{
                    descreasing = false;
                }
            }
            else if (user_choose.equals("descending")){
                if (a[i]>a[i+1]){
                    increasing = false;
                }
                else {
                    descreasing = false;
                }
            }
            else{
                System.out.println("Enterned incorrectly");
            }
        }

        if(increasing){
            System.out.println("Array in ascending order");
        } else if (descreasing) {
            System.out.println("Array in descending order");
        }
        else {
            System.out.println("Array without order");
        }
        scanner.close();
    }
}
