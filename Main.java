//Write a Java program to generate an ArrayIndexOutofBoundsException and handle it using catch statement.
import java.util.Scanner;

public class Main {
     public static void main(String[] args){
         Scanner sc=new Scanner(System.in);
         System.out.println("Enter the numbers: ");
         String[] input =sc.nextLine().split(" ");//new syntax learned
         int[ ] arr = new int[5];
         try{
             for (int i=0; i<input.length;i++){
                 arr[i] = Integer.parseInt(input[i]);
             }
         } catch (ArrayIndexOutOfBoundsException e){
             System.out.println("Exception caught: " + e);
         }
     }
}