
import java.io.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class PetCareScheduler {
    private static Map<String, Pet> pets = new HashMap<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        loadData();

        while (true) {
            System.out.println("\n--- Pet Care Scheduler ---");
            System.out.println("1. Register Pet");
            System.out.println("2. Schedule Appointment");
            System.out.println("3. Display Data");
            System.out.println("4. Generate Reports");
            System.out.println("5. Save & Exit");
            System.out.print("Choose an option: ");

            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1":
                    registerPet();
                    break;
                case "2":
                    scheduleAppointment();
                    break;
                case "3":
                    displayData();
                    break;
                case "4":
                    generateReports();
                    break;
                case "5":
                    saveData();
                    System.exit(0);
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    private static void registerPet() {
        System.out.print("Enter pet ID: ");
        String id = scanner.nextLine().trim();
        if (pets.containsKey(id)) {
            System.out.println("Pet ID already exists.");
            return;
        }
        System.out.print("Name: ");
        String name = scanner.nextLine().trim();
        System.out.print("Species: ");
        String species = scanner.nextLine().trim();
        System.out.print("Age: ");
        int age = Integer.parseInt(scanner.nextLine().trim());
        if (age < 0) {
            System.out.println("The age of a pet cannot be less than 0");
            return;
        }
        System.out.print("Owner Name: ");
        String owner = scanner.nextLine().trim();
        System.out.print("Contact Info: ");
        String contactInfo = scanner.nextLine().trim();

        pets.put(id, new Pet(id, name, species, age, owner, contactInfo));
        System.out.println("Pet registered successfully.");
    }

    private static void scheduleAppointment() {
        System.out.print("Enter pet ID: ");
        String id = scanner.nextLine().trim();
        Pet pet = pets.get(id);
        if (pet == null) {
            System.out.println("Pet not found.");
            return;
        }

        System.out.print("Appointment Type: ");
        String type = scanner.nextLine().trim();
        System.out.print("Date and Time (YYYY-MM-DD hh:mm) ");
        // Define a custom format to match your input
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

        // Parse the string into LocalDateTime using the formatter
        LocalDateTime dateTime = LocalDateTime.parse(scanner.nextLine(), formatter);
        System.out.print("Notes: ");
        String notes = scanner.nextLine().trim();

        pet.addAppointment(new Appointment(type, dateTime, notes));
        System.out.println("Appointment scheduled.");
    }

    private static void displayData() {
        if (pets.isEmpty()) {
            System.out.println("No pets registered.");
            return;
        }

        System.out.println("\nChoose an option to display:");
        System.out.println("1. All registered pets");
        System.out.println("2. All appointments for a specific pet");
        System.out.println("3. Upcoming appointments for all pets");
        System.out.println("4. Past appointment history for each pet");
        System.out.print("Enter your choice (1-4): ");
        String choice = scanner.nextLine().trim();

        switch (choice) {
            case "1":
                for (Pet pet : pets.values()) {
                    System.out.println(pet.getId() + ": " + pet.getName() + " (" + pet.getSpecies() +
                            "), Age: " + pet.getAge() + ", Owner: " + pet.getOwnerName());
                }
                break;

            case "2":
                System.out.print("Enter Pet ID: ");
                String petId = scanner.nextLine().trim();
                Pet pet = pets.get(petId);
                if (pet == null) {
                    System.out.println("Pet not found.");
                    return;
                }
                if (pet.getAppointments().isEmpty()) {
                    System.out.println("No appointments for this pet.");
                } else {
                    System.out.println("Appointments for " + pet.getName() + ":");
                    for (Appointment appt : pet.getAppointments()) {
                        System.out
                                .println("- " + appt.getDateTime() + " | " + appt.getType() + " | " + appt.getNotes());
                    }
                }
                break;

            case "3":
                System.out.println("Upcoming appointments for all pets:");
                for (Pet p : pets.values()) {
                    for (Appointment appt : p.getAppointments()) {
                        if (appt.getDateTime().isAfter(LocalDateTime.now())) {
                            System.out.println(p.getName() + ": " + appt.getDateTime() + " | " + appt.getType());
                        }
                    }
                }
                break;

            case "4":
                System.out.println("Past appointment history for each pet:");
                for (Pet p : pets.values()) {
                    System.out.println(p.getName() + ":");
                    boolean hasPast = false;
                    for (Appointment appt : p.getAppointments()) {
                        if (appt.getDateTime().isBefore(LocalDateTime.now())) {
                            hasPast = true;
                            System.out.println(
                                    "- " + appt.getDateTime() + " | " + appt.getType() + " | " + appt.getNotes());
                        }
                    }
                    if (!hasPast) {
                        System.out.println("  No past appointments.");
                    }
                }
                break;

            default:
                System.out.println("Invalid choice. Please enter a number from 1 to 4.");
        }
    }

    
    private static void generateReports() {
        System.out.println("\nChoose an option to generate report:");
        System.out.println("1. Pets with upcoming appointments in the next 7 days");
        System.out.println("2. Pets overdue for a vet visit in the last 6 months");
        System.out.print("Enter your choice (1 or 2): ");
        String choice = scanner.nextLine().trim();
        LocalDateTime now = LocalDateTime.now();
        switch (choice) {
            case "1":
                System.out.println("\nPets with upcoming appointments in the next 7 days:");
                
                LocalDateTime nextWeek = now.plusDays(7);

                for (Pet pet : pets.values()) {
                    for (Appointment appt : pet.getAppointments()) {
                        if (appt.getDateTime().isAfter(now) && appt.getDateTime().isBefore(nextWeek)) {
                            System.out.println(pet.getName() + " has an upcoming " + appt.getType() +
                                    " on " + appt.getDateTime());
                        }
                    }
                }
                break;
            case "2":
                System.out.println("\nPets overdue for a vet visit in the last 6 months:");
                LocalDateTime sixMonthsAgo = now.minusMonths(6);

                for (Pet pet : pets.values()) {
                    boolean hadRecentVetVisit = false;
                    for (Appointment appt : pet.getAppointments()) {
                        if (appt.getType().equalsIgnoreCase("vet visit") && appt.getDateTime().isAfter(sixMonthsAgo)) {
                            hadRecentVetVisit = true;
                            break;
                        }
                    }
                    if (!hadRecentVetVisit) {
                        System.out.println(pet.getName() + " is overdue for a vet visit.");
                    }
                }
                break;
            default:
                System.out.println("Invalid choice. Please enter a number from 1 or 2.");
        }
    }

    private static void saveData() {
        if (pets.size() == 0) {
            System.out.println("No data to save");
            return;
        }
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream("pets.ser"))) {
            out.writeObject(pets);
            System.out.println("Data saved.");
        } catch (IOException e) {
            System.out.println("Error saving data: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    private static void loadData() {
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream("pets.ser"))) {
            pets = (Map<String, Pet>) in.readObject();
            System.out.println("Data loaded.");
        } catch (FileNotFoundException e) {
            System.out.println("No existing data. Starting fresh.");
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error loading data: " + e.getMessage());
        }
    }
}
