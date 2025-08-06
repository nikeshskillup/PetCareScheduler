import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Scanner;

public class PetCareScheduler {
    private static ArrayList<Pet> pets = new ArrayList<>();
    private static ArrayList<Appointment> appointments = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        boolean exit = false;
        while (!exit) {
            showMenu();
            int choice = Integer.parseInt(scanner.nextLine());
            switch (choice) {
                case 1: addPet(); break;
                case 2: viewPets(); break;
                case 3: scheduleAppointment(); break;
                case 4: viewAppointments(); break;
                case 5: System.out.println("Exiting..."); exit = true; break;
                default: System.out.println("Invalid option. Try again.");
            }
        }
    }

    private static void showMenu() {
        System.out.println("\n--- Pet Care Scheduler ---");
        System.out.println("1. Add Pet");
        System.out.println("2. View Pets");
        System.out.println("3. Schedule Appointment");
        System.out.println("4. View Appointments");
        System.out.println("5. Exit");
        System.out.print("Choose an option: ");
    }

    private static void addPet() {
        System.out.print("Enter pet name: ");
        String name = scanner.nextLine();
        System.out.print("Enter pet type (Dog/Cat/etc.): ");
        String type = scanner.nextLine();
        System.out.print("Enter breed: ");
        String breed = scanner.nextLine();
        System.out.print("Enter birth year (e.g. 2021): ");
        int year = Integer.parseInt(scanner.nextLine());
        System.out.print("Enter birth month: ");
        int month = Integer.parseInt(scanner.nextLine());
        System.out.print("Enter birth day: ");
        int day = Integer.parseInt(scanner.nextLine());

        Pet pet = new Pet(name, type, breed, LocalDate.of(year, month, day));
        pets.add(pet);
        System.out.println("Pet added successfully.");
    }

    private static void viewPets() {
        if (pets.isEmpty()) {
            System.out.println("No pets found.");
        } else {
            System.out.println("\nList of Pets:");
            for (Pet pet : pets) {
                System.out.println(pet);
            }
        }
    }

    private static void scheduleAppointment() {
        if (pets.isEmpty()) {
            System.out.println("No pets found. Please add a pet first.");
            return;
        }

        System.out.println("Choose a pet by number:");
        for (int i = 0; i < pets.size(); i++) {
            System.out.println((i + 1) + ". " + pets.get(i));
        }

        int petIndex = Integer.parseInt(scanner.nextLine()) - 1;
        Pet pet = pets.get(petIndex);

        System.out.print("Enter service type (e.g. Grooming, Checkup): ");
        String service = scanner.nextLine();

        System.out.print("Enter appointment date (YYYY-MM-DD): ");
        LocalDate date = LocalDate.parse(scanner.nextLine());

        System.out.print("Enter appointment time (HH:MM): ");
        LocalTime time = LocalTime.parse(scanner.nextLine());

        Appointment appointment = new Appointment(pet, service, date, time);
        appointments.add(appointment);
        System.out.println("Appointment scheduled.");
    }

    private static void viewAppointments() {
        if (appointments.isEmpty()) {
            System.out.println("No appointments found.");
        } else {
            System.out.println("\nList of Appointments:");
            for (Appointment appointment : appointments) {
                System.out.println(appointment);
            }
        }
    }
}
