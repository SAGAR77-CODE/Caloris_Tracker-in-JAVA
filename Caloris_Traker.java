import java.util.*;

public class Caloris_Traker {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String Name;
        int Age;
        String Gender;
        float Weight;
        int Caloris = 0;

        System.out.println("___________________");
        System.out.println("Welcome to Caloris Traker");
        System.out.println("___________________");
        
        System.out.println("Enter your Name: ");
        Name = input.nextLine();

        System.out.println("Enter your Age: ");
        Age = input.nextInt();

        System.out.println("Enter your Gender: ");
        Gender = input.next();

        System.out.println("Enter your Weight: ");
        Weight = input.nextFloat();

        while (true) {
            System.out.println("How many Caloris did you eat in Breakfast?");
            Caloris += input.nextInt();
            System.out.println("How many Caloris did you eat in Lunch?");
            Caloris += input.nextInt();
            System.out.println("How many Caloris did you eat in Dinner?");
            Caloris += input.nextInt();
            System.out.println("Did you eat Something else?");
            Caloris += input.nextInt();
            System.out.println("So you Eat " + Caloris);
            if (Caloris >= 2000) {
                System.out.println("You should Check what you eat");
                System.out.println("!DARSHAN??");
                break;
            }
            else{
                System.out.println("Welldone Keep Going");
                break;
            }
        }
    }
}
