import java.io.*;
import java.util.*;

/**
 * Main app to run the Barber Points Services Tracker.
 */
public class BarberPointsServicesTracker {
    private static final Scanner scanner = new Scanner(System.in);
    private static Map<String, Cliente> clientes = new HashMap<>();

    public static void main(String[] args) {
        loadClientsFromFile();

        boolean running = true;

        while (running) {
            System.out.println("\n=== Barber Points Services Tracker ===");
            System.out.println("1. Register Client");
            System.out.println("2. Log Service Event");
            System.out.println("3. Display Clients");
            System.out.println("4. Display Client Service Events");
            System.out.println("5. Generate Reports");
            System.out.println("6. Save and Exit");
            System.out.print("Choose an option: ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    registerClient();
                    break;
                case "2":
                    logServiceEvent();
                    break;
                case "3":
                    displayClients();
                    break;
                case "4":
                    displayClientEvents();
                    break;
                case "5":
                    generateReports();
                    break;
                case "6":
                    saveClientsToFile();
                    running = false;
                    System.out.println("Data saved. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please select 1-6.");
            }
        }

        scanner.close();
    }

    private static void registerClient() {
        System.out.print("Enter Client ID: ");
        String id = scanner.nextLine().trim();

        if (id.isEmpty()) {
            System.out.println("Error: Client ID cannot be empty.");
            return;
        }

        if (clientes.containsKey(id)) {
            System.out.println("Error: Client ID already exists.");
            return;
        }

        System.out.print("Enter Client Name: ");
        String name = scanner.nextLine().trim();

        if (name.isEmpty()) {
            System.out.println("Error: Client name cannot be empty.");
            return;
        }

        System.out.print("Enter Address: ");
        String address = scanner.nextLine().trim();

        Cliente cliente = new Cliente(id, name, address);
        clientes.put(id, cliente);

        System.out.println("Client registered successfully on " + cliente.getJoinDate());
    }

    private static void logServiceEvent() {
        System.out.print("Enter Client ID: ");
        String id = scanner.nextLine().trim();

        Cliente cliente = clientes.get(id);

        if (cliente == null) {
            System.out.println("Error: Client ID not found.");
            return;
        }

        int serviceId;
        while (true) {
            try {
                System.out.println("Select service:");
                System.out.println("1. Haircut");
                System.out.println("2. Beard");
                System.out.println("3. Eyebrows");
                System.out.print("Enter service ID: ");

                serviceId = Integer.parseInt(scanner.nextLine().trim());

                if (serviceId < 1 || serviceId > 3) {
                    System.out.println("Invalid service ID. Choose 1, 2, or 3.");
                    continue;
                }

                break;
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Enter a number.");
            }
        }

        int serviceItems;
        while (true) {
            try {
                System.out.print("Enter quantity of services: ");
                serviceItems = Integer.parseInt(scanner.nextLine().trim());

                if (serviceItems <= 0) {
                    throw new IllegalArgumentException();
                }

                break;
            } catch (NumberFormatException e) {
                System.out.println("Invalid quantity. Must be a positive integer.");
            } catch (IllegalArgumentException e) {
                System.out.println("Invalid quantity. Must be greater than 0.");
            }
        }

        ServiceEvents event = new ServiceEvents(serviceId, serviceItems);
        cliente.addEvent(event);

        System.out.println("Service event logged successfully!");
        System.out.println("Service: " + event.getServiceName());
        System.out.println("Quantity: " + event.getServiceItems());
        System.out.println("Points earned: " + event.getBarberPoints());
    }

    private static void displayClients() {
        if (clientes.isEmpty()) {
            System.out.println("No clients registered.");
            return;
        }

        System.out.println("\n=== Registered Clients ===");
        for (Cliente c : clientes.values()) {
            System.out.println(
                "ID: " + c.getId() +
                ", Name: " + c.getName() +
                ", Address: " + c.getAddress() +
                ", Joined: " + c.getJoinDate() +
                ", Total Services: " + c.getTotalServices() +
                ", Total Points: " + c.getTotalPoints()
            );
        }
    }

    private static void displayClientEvents() {
        System.out.print("Enter Client ID: ");
        String id = scanner.nextLine().trim();

        Cliente cliente = clientes.get(id);

        if (cliente == null) {
            System.out.println("Client not found.");
            return;
        }

        System.out.println("\n=== Service Events for " + cliente.getName() + " ===");

        if (cliente.getEvents().isEmpty()) {
            System.out.println("No events logged.");
            return;
        }

        for (ServiceEvents event : cliente.getEvents()) {
            System.out.println(event);
            System.out.println("--------------------------");
        }

        System.out.println("Total Services: " + cliente.getTotalServices());
        System.out.println("Total Points: " + cliente.getTotalPoints());
    }

    private static void generateReports() {
        if (clientes.isEmpty()) {
            System.out.println("No clients registered.");
            return;
        }

        Cliente topClient = null;
        int totalCommunityServices = 0;
        double totalCommunityPoints = 0.0;

        int haircutCount = 0;
        int beardCount = 0;
        int eyebrowsCount = 0;

        for (Cliente cliente : clientes.values()) {
            if (topClient == null || cliente.getTotalPoints() > topClient.getTotalPoints()) {
                topClient = cliente;
            }

            totalCommunityServices += cliente.getTotalServices();
            totalCommunityPoints += cliente.getTotalPoints();

            for (ServiceEvents event : cliente.getEvents()) {
                switch (event.getServiceId()) {
                    case 1:
                        haircutCount += event.getServiceItems();
                        break;
                    case 2:
                        beardCount += event.getServiceItems();
                        break;
                    case 3:
                        eyebrowsCount += event.getServiceItems();
                        break;
                    default:
                        break;
                }
            }
        }

        System.out.println("\n=== Reports ===");
        System.out.println("Top Client:");
        System.out.println("ID: " + topClient.getId());
        System.out.println("Name: " + topClient.getName());
        System.out.println("Points: " + topClient.getTotalPoints());

        System.out.println("\nCommunity Totals:");
        System.out.println("Total Services: " + totalCommunityServices);
        System.out.println("Total Points: " + totalCommunityPoints);

        System.out.println("\nServices Breakdown:");
        System.out.println("Haircut: " + haircutCount);
        System.out.println("Beard: " + beardCount);
        System.out.println("Eyebrows: " + eyebrowsCount);

        String mostRequestedService = "Haircut";
        int max = haircutCount;

        if (beardCount > max) {
            max = beardCount;
            mostRequestedService = "Beard";
        }

        if (eyebrowsCount > max) {
            mostRequestedService = "Eyebrows";
        }

        System.out.println("Most Requested Service: " + mostRequestedService);
    }

    private static void saveClientsToFile() {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream("clients.ser"))) {
            out.writeObject(clientes);
        } catch (IOException e) {
            System.out.println("Error saving data: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    private static void loadClientsFromFile() {
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream("clients.ser"))) {
            clientes = (Map<String, Cliente>) in.readObject();
            System.out.println("Client data loaded.");
        } catch (FileNotFoundException e) {
            System.out.println("No saved data found. Starting fresh.");
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error loading data: " + e.getMessage());
        }
    }
}