import java.util.Scanner;
public class PositiveNegatifZero {
    public static void main(String[] args){
    Scanner scanner = new Scanner(System.in);
    System.out.print("Check Your Numer");
    int number = scanner.nextInt();
    if (number >0){
         System.out.print("Positif");}
    else if (number <0){
         System.out.print("Negative");}
    else {System.out.print("Zero");}
    }
    
}
