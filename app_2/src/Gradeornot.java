import java.util.Scanner;
public class Gradeornot {
    public static void main(String[] args){
    Scanner scanner = new Scanner(System.in);
    System.out.print(" Grade or Not");
    int Grade = scanner.nextInt();
    if (Grade >= 70 && Grade <= 100){
         System.out.print("Grade is Pass");}
    else if (Grade >= 0 && Grade <=69){
         System.out.print("Grade is Fail");}
    else {System.out.print("Invalid Number");}

    }
}
