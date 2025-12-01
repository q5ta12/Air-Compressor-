import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        ArrayList<Compressor> list = new ArrayList<>();

        System.out.println("=== Air Compressor Maintenance Program ===");

        System.out.print("Enter Compressor Name: ");
        String name = input.nextLine();

        System.out.print("Enter Model: ");
        String model = input.nextLine();

        System.out.print("Enter Location: ");
        String location = input.nextLine();

        System.out.print("Enter Running Hours: ");
        int hours = input.nextInt();

        // المدخلات الخاصة بكل الصيانات
        System.out.print("Enter Oil Change Duration (hours): ");
        int oilD = input.nextInt();

        System.out.print("Enter Filter Change Duration (hours): ");
        int filterD = input.nextInt();

        System.out.print("Enter Annual Check Duration (months): ");
        int annualM = input.nextInt();

        System.out.print("Enter Current Running Hours: ");
        int currentHours = input.nextInt();

        System.out.print("Enter Months Since Last Check: ");
        int currentMonths = input.nextInt();

        // إضافة كائن واحد يحتوي كل الصيانات
        list.add(new Maintenance(name, model, location, hours, oilD, filterD, annualM));

        System.out.println("\n=== Maintenance Result ===");
        for (Compressor c : list) {
            c.performMaintenance(currentHours, currentMonths);
        }

        input.close();
    }
}