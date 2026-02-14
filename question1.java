
import java.util.Scanner;

public class question1 {


    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        double sum_of_average = 0;

        System.out.print("Enter the numbper of experiment: ");
        int numExperiment = input.nextInt();

        if (numExperiment > 0) {
            for (int i = 1; i <= numExperiment; i++) {
                System.out.print("Provide the temperature for morning in degree celcius: ");
                double morningTemp = input.nextDouble();

                System.out.print("Provide the temperature for evening in degree celcius: ");
                double eveningTemp = input.nextDouble();

                double averageTemp = (morningTemp + eveningTemp) / 2;
                if (averageTemp > 100) {
                    System.out.println("Experiment " + i + ": " + averageTemp + "°C - STATUS: UNSTABLE");
                } else {

                    System.out.println("Experiment " + i + ": " + averageTemp + "°C - STATUS: NORMAL");
                }

                sum_of_average += averageTemp;

            }
            double totalAverage = sum_of_average / numExperiment;
            System.out.println("The total average is: " + totalAverage + "°C");
        } else {
            System.out.println("No experiment");
            System.out.println("Try again");
        }

    }
}

