import java.util.Scanner;

public class TemperatureConverter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter temperature: ");
        double temp = sc.nextDouble();
        System.out.print("Convert to (C/F): ");
        char choice = sc.next().charAt(0);
        
        if(choice == 'C' || choice == 'c') {
            double c = (temp - 32) * 5/9;
            System.out.println("Temperature in Celsius: " + c);
        } else if(choice == 'F' || choice == 'f') {
            double f = (temp * 9/5) + 32;
            System.out.println("Temperature in Fahrenheit: " + f);
        } else {
            System.out.println("Invalid choice!");
        }
        sc.close();
    }
}
