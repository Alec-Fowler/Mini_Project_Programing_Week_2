import java.util.Scanner;

public class Mini_Project {
    public static void main(String[] args) {
        String firstName = "";
        String lastName = "";
        int age = 0;
        double height = 0;
        double studyTimeMinutes = 0;
        String studyTimeHours = "";
        Scanner usrInput = new Scanner(System.in);
        System.out.println("Enter first name: ");
        firstName = usrInput.nextLine();
        System.out.println("Enter last name: ");
        lastName = usrInput.nextLine();
        System.out.println("Enter Age: ");
        age = Integer.parseInt(usrInput.nextLine());
        System.out.println("Enter Height in cm: ");
        height = (Integer.parseInt(usrInput.nextLine()));
        System.out.println("Enter daily study time (Minutes): ");
        studyTimeMinutes = Double.parseDouble(usrInput.nextLine());
        studyTimeHours = (studyTimeMinutes / 60) + " Hours " + (studyTimeMinutes % 60) + "Minutes";
        System.out.println("--- USER PROFILE ---");
        System.out.println("Name: " + firstName + " " + lastName);
        System.out.println("Age: " + age + " Years");
        https://www.w3schools.com/java/ref_string_format.asp
        System.out.printf("Height: %.2f%n", (height / 100));
        System.out.println("Daily Study Time: " + studyTimeHours);
        System.out.println("Weekly Study Time: " + (studyTimeMinutes * 7) / 60 + " Hours "+ (studyTimeMinutes * 7 % 60) + " Minutes");
        System.out.println("Press any Key to continue...");
        usrInput.nextLine();
        usrInput.close();



    }
}
