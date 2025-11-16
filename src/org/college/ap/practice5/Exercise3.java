package org.college.ap.practice5;
import java.util.Scanner;
import java.security.SecureRandom;
public class Exercise3 {
public static void main(String[] args) {

    SecureRandom random =new SecureRandom();
    Scanner scanner = new Scanner(System.in);

    System.out.println("Enter how many values will be in the array:");
    int a = scanner.nextInt();

    int[] b = new int[a];

    System.out.println("Your array:");
    for (int i =0; i<b.length; i++){
        b[i] = random.nextInt(101);
        System.out.println(b[i]);
    }

    System.out.println("Enter the index of the number you want to change: ");
    int x = scanner.nextInt();

    System.out.println("Enter the number you want to change to:");
    b[x]= scanner.nextInt();
    System.out.println("Array number changed");

    System.out.println("Modified array");
    for (int i =0; i<b.length; i++){
        System.out.println(b[i]);
    }
    scanner.close();
    }
}
