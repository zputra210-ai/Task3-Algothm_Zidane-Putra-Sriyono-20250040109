import java.util.Scanner;
public class GradeClassification {
    public static void main(String[] args){
    Scanner scanner = new Scanner (System.in);
    System.out.print("Score");
    int Score = scanner.nextInt();
    if (Score >= 80 && Score <= 100){
         System.out.print("Score is A");}
    else if (Score >= 70 && Score <= 79){
         System.out.print("Score is B");}
    else if (Score >= 60 && Score <= 69){
         System.out.print("Score is C");}
    else if (Score >= 50 && Score <= 59){
         System.out.print("Score is D");}
    else if (Score >= 0 && Score <= 49){
         System.out.print("Score is E");}
    else {System.out.print("Invalid Number");} 
    }
    
}
