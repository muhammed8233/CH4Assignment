import java.util.Scanner;
public class TotalAverage {


    public static int calculateAge(int age){
        return age;
    }
    public static double calculateAverage(double average){
        return average / 5;
    }

    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        double average = 0;

        for (int i = 1; i <= 5; i++){
            System.out.println("Enter age");
            int age = input.nextInt();
            average += calculateAge(age);
        }
        System.out.println(calculateAverage(average));
    }
}
