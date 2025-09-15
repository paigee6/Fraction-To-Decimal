//Import classes that are already made to help us:
//Scanner class lets use the user input values into our program:
import java.util.Scanner;

public class Main {
  public static void main (String [] args) {
    //Create an object of type Scanner
    //This lets us suse the Scanner class's methods:
    //Format: CLASSNAME OBJECTNAME = new CLASSNAME(PARAMETERS);
    Scanner input = new Scanner(System.in);
    System.out.println("Enter a numerator");
    double numerator = input.nextDouble();
    System.out.println("Enter a denominator"); 
    double denominator = input.nextDouble();
    double sum = (double)(numerator)/denominator;  System.out.println(numerator+"\t+\t"+denominator+"\t=\t"+(numerator+denominator));
    
    System.out.println(numerator+"\t-\t"+denominator+"\t=\t"+(numerator-denominator));
    System.out.println(numerator+"\t*\t"+denominator+"\t=\t"+(numerator*denominator));
      System.out.println(numerator+"\t/\t"+denominator+"\t=\t"+(numerator/denominator));
  }
  }