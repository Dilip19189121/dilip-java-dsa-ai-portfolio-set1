// Review complete for Set 1
// Ready for full simulator project
public class Main {

    public static void main(String[] args) {

// Patient risk decision*

        String patientName = "Dilip";

        int heartRate = 85;

        String risk;

        if (heartRate > 80) {

            risk = "High - AI Alert for Healthcare App";

        } else {

            risk = "Low";

        }

        System.out.println("Patient " + patientName + " Risk: " + risk);

// Investment decision*

        double returnRate = 12.5;

        if (returnRate > 10) {

            System.out.println("Investment " + returnRate + "% - Profitable - AI Modeling Alert!");

        } else {

            System.out.println("Investment Normal");

        }

    }

}