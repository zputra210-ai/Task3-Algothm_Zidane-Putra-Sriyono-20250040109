import java.util.Scanner;
public class calculatorcalories {
    public static void main(String[] args){
    Scanner scanner = new Scanner (System.in);
    double running = 12.0;
    double pushup = 200.0 / 30;
    double plank = 5.0;

    System.out.println("Durasi Lari dalam menit:");
        double runningMinute = scanner.nextDouble();
    System.out.println("Durasi Pushup dalam menit:");
        double pushupMinute =  scanner.nextDouble();
    System.out.println("Durasi Plank dalam menit:");
        double plankMinute = scanner.nextDouble();

    double caloriesRunning = runningMinute * running;
    double caloriesPushup = pushupMinute * pushup;
    double caloriesPlank = plankMinute * plank;
    double totalCalories = caloriesRunning + caloriesPushup + caloriesPlank;

    System.out.println("Kalori dari Lari:" + String.format("%.2f", caloriesRunning) + "Kalori");
    System.out.println("Kalori dari PushUp:" + String.format("%.2f", caloriesPushup) + "Kalori");
    System.out.println("Kalori dari Plank:" + String.format("%.2f", caloriesPlank) + "Kalori");

    scanner.close();

    }
    
}
