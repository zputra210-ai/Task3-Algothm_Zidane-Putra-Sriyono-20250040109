import java.util.Scanner;
public class LargestNumber {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.print("Nilai a: ");
            int a = input.nextInt();
        System.out.print("Nilai b: ");
            int b = input.nextInt();
        System.out.print("Nilai c: ");
            int c = input.nextInt();

        if (a >= b && a >= c)
            {System.out.println("The Large Number is a = " + a);}
        else if (b >= a && b >= c)
            {System.out.println("The Large Number is b = " + b);}
        else
            {System.out.println("The Large Number is c =" + c);}
    }
    
}
