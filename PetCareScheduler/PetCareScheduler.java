import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeParseException;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class PetCareScheduler {
    private static final Scanner scanner = new Scanner(System.in);
    private static Map<String, Pet> listaPets = new HashMap<>();

    public static void main(String[] args) {
        loadInfo();

        boolean running = true;

        while (running) {
            System.out.println("\n=== PetCare Scheduler ===");
            System.out.println("1. Register a Pet");
            System.out.println("2. Schedule an Appointment");
            System.out.println("3. Show Records");
            System.out.println("4. Generate Reports");
            System.out.println("5. Save info and Exit");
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
                    showRecordsMenu();
                    break;
                case "4":
                    generateReports();
                    break;
                case "5":
                    saveInfo();
                    running = false;
                    System.out.println("Saving and exiting. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please select 1-5.");
            }
        }

        scanner.close();
    }

    private static void registerPet() {
        try {
            System.out.print("Enter Pet ID: ");
            String petId = scanner.nextLine().trim();

            if (petId.isEmpty()) {
                System.out.println("Error: Pet ID cannot be empty.");
                return;
            }

            if (listaPets.containsKey(petId)) {
                System.out.println("Error: Pet ID already registered.");
                return;
            }

            System.out.print("Enter Pet Name: ");
            String petName = scanner.nextLine().trim();

            if (petName.isEmpty()) {
                System.out.println("Error: Pet name cannot be empty.");
                return;
            }

            System.out.print("Enter Species/Breed: ");
            String speciesName = scanner.nextLine().trim();

            if (speciesName.isEmpty()) {
                System.out.println("Error: Species/Breed cannot be empty.");
                return;
            }

            System.out.print("Enter Age: ");
            int age = Integer.parseInt(scanner.nextLine().trim());

            if (age < 0 || age > 70) {
                System.out.println("Error: Invalid age.");
                return;
            }

            System.out.print("Enter Owner Name: ");
            String ownerName = scanner.nextLine().trim();

            if (ownerName.isEmpty()) {
                System.out.println("Error: Owner name cannot be empty.");
                return;
            }

            System.out.print("Enter Contact Info: ");
            String contactInfo = scanner.nextLine().trim();

            if (contactInfo.isEmpty()) {
                System.out.println("Error: Contact info cannot be empty.");
                return;
            }

            System.out.print("Enter Register Date (YYYY-MM-DD) or press Enter for today: ");
            String dateInput = scanner.nextLine().trim();

            LocalDate registerDate;
            if (dateInput.isEmpty()) {
                registerDate = LocalDate.now();
            } else {
                registerDate = LocalDate.parse(dateInput);
            }

            Pet pet = new Pet(petId, petName, speciesName, age, ownerName, contactInfo, registerDate);
            listaPets.put(petId, pet);

            System.out.println("Pet registered successfully!");
        } catch (NumberFormatException e) {
            System.out.println("Error: Age must be a valid number.");
        } catch (DateTimeParseException e) {
            System.out.println("Error: Invalid date format. Use YYYY-MM-DD.");
        } catch (Exception e) {
            System.out.println("Unexpected error: " + e.getMessage());
        }
    }

    private static void scheduleAppointment() {
        System.out.print("Enter Pet ID: ");
        String petId = scanner.nextLine().trim();

        Pet pet = listaPets.get(petId);

        if (pet == null) {
            System.out.println("Error: Pet ID not found.");
            return;
        }

        String appointmentType;
        while (true) {
            System.out.println("Select appointment type:");
            System.out.println("1. Vet Visit");
            System.out.println("2. Vaccination");
            System.out.println("3. Grooming");
            System.out.print("Enter option: ");

            String option = scanner.nextLine().trim();

            switch (option) {
                case "1":
                    appointmentType = "Vet Visit";
                    break;
                case "2":
                    appointmentType = "Vaccination";
                    break;
                case "3":
                    appointmentType = "Grooming";
                    break;
                default:
                    System.out.println("Invalid option. Choose 1, 2, or 3.");
                    continue;
            }
            break;
        }

        try {
            System.out.print("Enter appointment date and time (YYYY-MM-DDTHH:MM): ");
            String dateTimeInput = scanner.nextLine().trim();
            LocalDateTime appointmentDateTime = LocalDateTime.parse(dateTimeInput);

            System.out.print("Enter notes (optional): ");
            String notes = scanner.nextLine().trim();

            Appointment appointment = new Appointment(appointmentType, appointmentDateTime, notes);
            pet.addAppointment(appointment);

            System.out.println("Appointment scheduled successfully!");
        } catch (DateTimeParseException e) {
            System.out.println("Error: Invalid date/time format. Use YYYY-MM-DDTHH:MM");
        } catch (Exception e) {
            System.out.println("Unexpected error: " + e.getMessage());
        }
    }

    private static void showRecordsMenu() {
        System.out.println("\n=== Show Records ===");
        System.out.println("1. Show all registered pets");
        System.out.println("2. Show all appointments for a specific pet");
        System.out.println("3. Show upcoming appointments for all pets");
        System.out.println("4. Show past appointment history for each pet");
        System.out.print("Choose an option: ");

        String option = scanner.nextLine().trim();

        switch (option) {
            case "1":
                displayPets();
                break;
            case "2":
                displayAppointmentsForPet();
                break;
            case "3":
                displayUpcomingAppointments();
                break;
            case "4":
                displayPastAppointments();
                break;
            default:
                System.out.println("Invalid option.");
        }
    }

    private static void displayPets() {
        if (listaPets.isEmpty()) {
            System.out.println("No pets registered.");
            return;
        }

        System.out.println("\n=== Registered Pets ===");
        for (Pet pet : listaPets.values()) {
            System.out.println(pet);
            System.out.println("----------------------------");
        }
    }

    private static void displayAppointmentsForPet() {
        System.out.print("Enter Pet ID: ");
        String petId = scanner.nextLine().trim();

        Pet pet = listaPets.get(petId);

        if (pet == null) {
            System.out.println("Pet not found.");
            return;
        }

        System.out.println("\n=== Appointments for " + pet.getPetName() + " ===");

        if (pet.getAppointments().isEmpty()) {
            System.out.println("No appointments found.");
            return;
        }

        for (Appointment appointment : pet.getAppointments()) {
            System.out.println(appointment);
            System.out.println("----------------------------");
        }
    }

    private static void displayUpcomingAppointments() {
        boolean found = false;

        System.out.println("\n=== Upcoming Appointments ===");
        for (Pet pet : listaPets.values()) {
            for (Appointment appointment : pet.getAppointments()) {
                if (appointment.isUpcoming()) {
                    found = true;
                    System.out.println("Pet: " + pet.getPetName() + " (ID: " + pet.getPetId() + ")");
                    System.out.println(appointment);
                    System.out.println("----------------------------");
                }
            }
        }

        if (!found) {
            System.out.println("No upcoming appointments found.");
        }
    }

    private static void displayPastAppointments() {
        boolean found = false;

        System.out.println("\n=== Past Appointment History ===");
        for (Pet pet : listaPets.values()) {
            boolean petHasPastAppointments = false;

            for (Appointment appointment : pet.getAppointments()) {
                if (appointment.isPast()) {
                    if (!petHasPastAppointments) {
                        found = true;
                        petHasPastAppointments = true;
                        System.out.println("Pet: " + pet.getPetName() + " (ID: " + pet.getPetId() + ")");
                    }
                    System.out.println(appointment);
                    System.out.println("----------------------------");
                }
            }
        }

        if (!found) {
            System.out.println("No past appointments found.");
        }
    }

    private static void generateReports() {
        System.out.println("\n=== Reports ===");
        reportUpcomingNextWeek();
        reportOverdueVetVisits();
    }

    private static void reportUpcomingNextWeek() {
        System.out.println("\nPets with appointments in the next 7 days:");

        boolean found = false;
        LocalDateTime now = LocalDateTime.now();
        LocalDateTime nextWeek = now.plusDays(7);

        for (Pet pet : listaPets.values()) {
            for (Appointment appointment : pet.getAppointments()) {
                if (appointment.getAppointmentDateTime().isAfter(now) &&
                    appointment.getAppointmentDateTime().isBefore(nextWeek)) {
                    found = true;
                    System.out.println("Pet: " + pet.getPetName() +
                                       ", Appointment: " + appointment.getAppointmentType() +
                                       ", Date: " + appointment.getAppointmentDateTime());
                }
            }
        }

        if (!found) {
            System.out.println("No pets with appointments in the next 7 days.");
        }
    }

    private static void reportOverdueVetVisits() {
        System.out.println("\nPets with overdue vet visits (no vet visit in the last 6 months):");

        boolean found = false;
        LocalDateTime sixMonthsAgo = LocalDateTime.now().minusMonths(6);

        for (Pet pet : listaPets.values()) {
            Appointment lastVetVisit = pet.getLastVetVisit();

            if (lastVetVisit == null || lastVetVisit.getAppointmentDateTime().isBefore(sixMonthsAgo)) {
                found = true;
                System.out.println("Pet: " + pet.getPetName() + " (ID: " + pet.getPetId() + ")");
            }
        }

        if (!found) {
            System.out.println("No pets with overdue vet visits.");
        }
    }

    private static void saveInfo() {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream("pets_info.ser"))) {
            out.writeObject(listaPets);
            System.out.println("Data saved successfully.");
        } catch (IOException e) {
            System.out.println("Error saving data: " + e.getMessage());
        } finally {
            System.out.println("Save operation finished.");
        }
    }

    @SuppressWarnings("unchecked")
    private static void loadInfo() {
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream("pets_info.ser"))) {
            listaPets = (Map<String, Pet>) in.readObject();
            System.out.println("Data loaded successfully.");
        } catch (FileNotFoundException e) {
            System.out.println("No saved data found. Starting fresh.");
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error loading data: " + e.getMessage());
        }
    }
}