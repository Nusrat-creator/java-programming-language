package chapter10;

import java.util.Scanner;

public class Main {
    private static final int MAX_DINOSAURS = 50;
    private static final int MAX_EMPLOYEES = 50;
    private static final int MAX_GUEST_CAPACITY = 500;
    private static final double STANDARD_TICKET_PRICE = 45.00;

    private static final Scanner scanner = new Scanner(System.in);
    private static final Dinosaur[] dinosaurs = new Dinosaur[MAX_DINOSAURS];
    private static int dinoCount = 0;

    private static final Employee[] employees = new Employee[MAX_EMPLOYEES];
    private static int employeeCount = 0;

    private static int ticketsSold = 0;
    private static double ticketRevenue = 0.0;

    public static void main(String[] args) {
        initializeSampleData();

        while (true) {
            printMainMenu();
            int choice = readIntInput("Enter your choice: ");
            handleMenuChoice(choice);
        }
    }

    private static void initializeSampleData() {
        addDinosaur(new HerbivoreDinosaur("D-101", "Bella", "Triceratops", 12,
                "Valley Paddock", "Healthy", "Ferns & cycads"));
        addDinosaur(new CarnivoreDinosaur("D-102", "Rexy", "Tyrannosaurus Rex", 18,
                "Apex Enclosure", "Healthy", "Whole prey"));
        addDinosaur(new OmnivoreDinosaur("D-103", "Ollie", "Gallimimus", 7,
                "Savanna Flats", "Healthy", "Fruits, insects & leafy greens"));

        addEmployee(new ParkRanger("E-201", "Owen", "Morning", "Valley Paddock", "North Fence"));
        addEmployee(new Janitor("E-202", "Sam", "Day", "Visitor Plaza", "Pathway & habitat cleanup"));
        addEmployee(new Veterinarian("E-203", "Ellie", "Full Day", "Medical Bay", "Reptile & dinosaur care"));
        addEmployee(new TourGuide("E-204", "Maya", "Day", "Savanna Flats", "Cretaceous Safari Trail"));
        addEmployee(new MaintenanceWorker("E-205", "Toby", "Night", "Apex Enclosure", "High-voltage fencing & gates"));
        addEmployee(new SecurityPersonnel("E-206", "Marcus", "Evening", "Main Gate", "Level-3 Containment Response"));
    }

    private static void printMainMenu() {
        System.out.println("\n=== Mesozoic Eden Park Manager ===");
        System.out.println("1. Manage Dinosaurs");
        System.out.println("2. Manage Employees");
        System.out.println("3. Manage Tickets");
        System.out.println("4. Check Park Status");
        System.out.println("5. Handle Special Events");
        System.out.println("6. Exit");
    }

    private static int readIntInput(String prompt) {
        while (true) {
            System.out.print(prompt);
            if (scanner.hasNextInt()) {
                int value = scanner.nextInt();
                scanner.nextLine();
                return value;
            }
            System.out.println("Please enter a valid number.");
            scanner.nextLine();
        }
    }

    private static String readNonBlankInput(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine();
            if (line != null && !line.isBlank()) {
                return line.trim();
            }
            System.out.println("Input cannot be blank.");
        }
    }

    public static String readOptionalInput(String prompt, String currentValue) {
        System.out.print(prompt + " [" + currentValue + "]: ");
        String line = scanner.nextLine();
        if (line == null || line.isBlank()) {
            return currentValue;
        }
        return line.trim();
    }

    private static int readOptionalIntInput(String prompt, int currentValue) {
        while (true) {
            System.out.print(prompt + " [" + currentValue + "]: ");
            String line = scanner.nextLine();
            if (line == null || line.isBlank()) {
                return currentValue;
            }
            try {
                return Integer.parseInt(line.trim());
            } catch (NumberFormatException ex) {
                System.out.println("Please enter a valid integer or press Enter to keep current value.");
            }
        }
    }

    private static boolean addDinosaur(Dinosaur dino) {
        if (dinoCount >= MAX_DINOSAURS) {
            System.out.println("Dinosaur capacity reached.");
            return false;
        }
        dinosaurs[dinoCount++] = dino;
        return true;
    }

    private static int findDinosaurIndexById(String id) {
        if (id == null) {
            return -1;
        }
        for (int i = 0; i < dinoCount; i++) {
            if (dinosaurs[i].getId().equalsIgnoreCase(id.trim())) {
                return i;
            }
        }
        return -1;
    }

    private static void searchDinosaurs() {
        String query = readNonBlankInput("Enter dinosaur ID, name, species, or category to search: ");
        boolean found = false;
        String lower = query.toLowerCase();
        for (int i = 0; i < dinoCount; i++) {
            Dinosaur d = dinosaurs[i];
            if (d.getId().equalsIgnoreCase(query)
                    || d.getName().toLowerCase().contains(lower)
                    || d.getSpecies().toLowerCase().contains(lower)
                    || d.getCategoryName().toLowerCase().contains(lower)) {
                d.displayProfile();
                found = true;
            }
        }
        if (!found) {
            System.out.println("No matching dinosaur found for \"" + query + "\".");
        }
    }

    private static void editDinosaurById(String id) {
        int index = findDinosaurIndexById(id);
        if (index == -1) {
            System.out.println("Dinosaur not found.");
            return;
        }
        Dinosaur d = dinosaurs[index];
        System.out.println("Editing dinosaur (press Enter to keep current value):");

        String name = readOptionalInput("Name", d.getName());
        int age = readOptionalIntInput("Age", d.getAge());
        String enclosure = readOptionalInput("Enclosure", d.getEnclosure());
        String health = readOptionalInput("Health Status", d.getHealthStatus());
        String activity = readOptionalInput("Current Activity", d.getCurrentActivity());

        d.setName(name);
        d.setAge(age);
        d.setEnclosure(enclosure);
        d.setHealthStatus(health);
        d.setCurrentActivity(activity);
        d.editSubclassDetails(scanner);

        System.out.println("Dinosaur profile updated.");
    }

    private static boolean removeDinosaurById(String id) {
        int index = findDinosaurIndexById(id);
        if (index == -1) {
            return false;
        }
        for (int i = index; i < dinoCount - 1; i++) {
            dinosaurs[i] = dinosaurs[i + 1];
        }
        dinosaurs[dinoCount - 1] = null;
        dinoCount--;
        return true;
    }

    private static boolean addEmployee(Employee emp) {
        if (employeeCount >= MAX_EMPLOYEES) {
            System.out.println("Employee capacity reached.");
            return false;
        }
        employees[employeeCount++] = emp;
        return true;
    }

    private static int findEmployeeIndexById(String id) {
        if (id == null) {
            return -1;
        }
        for (int i = 0; i < employeeCount; i++) {
            if (employees[i].getId().equalsIgnoreCase(id.trim())) {
                return i;
            }
        }
        return -1;
    }

    private static void searchEmployees() {
        String query = readNonBlankInput("Enter employee ID, name, role, or zone to search: ");
        boolean found = false;
        String lower = query.toLowerCase();
        for (int i = 0; i < employeeCount; i++) {
            Employee e = employees[i];
            if (e.getId().equalsIgnoreCase(query)
                    || e.getName().toLowerCase().contains(lower)
                    || e.getRole().toLowerCase().contains(lower)
                    || e.getAssignedZone().toLowerCase().contains(lower)) {
                e.displayProfile();
                found = true;
            }
        }
        if (!found) {
            System.out.println("No matching employee found for \"" + query + "\".");
        }
    }

    private static void editEmployeeById(String id) {
        int index = findEmployeeIndexById(id);
        if (index == -1) {
            System.out.println("Employee not found.");
            return;
        }
        Employee e = employees[index];
        System.out.println("Editing employee (press Enter to keep current value):");

        String name = readOptionalInput("Name", e.getName());
        String shift = readOptionalInput("Shift", e.getShift());
        String zone = readOptionalInput("Assigned Zone", e.getAssignedZone());
        String status = readOptionalInput("Duty Status", e.getDutyStatus());

        e.setName(name);
        e.setShift(shift);
        e.setAssignedZone(zone);
        e.setDutyStatus(status);
        e.editSubclassDetails(scanner);

        System.out.println("Employee profile updated.");
    }

    private static void manageEmployeeSchedules() {
        while (true) {
            System.out.println("\n--- Employee Schedules ---");
            System.out.println("1. View All Schedules");
            System.out.println("2. Update Shift & Zone by Employee ID");
            System.out.println("3. Back to Employee Menu");

            int choice = readIntInput("Choose an option: ");
            try {
                switch (choice) {
                    case 1:
                        if (employeeCount == 0) {
                            System.out.println("No employees scheduled.");
                        } else {
                            for (int i = 0; i < employeeCount; i++) {
                                Employee e = employees[i];
                                System.out.printf("ID: %s | Name: %s | Role: %s | Shift: %s | Zone: %s | Status: %s%n",
                                        e.getId(), e.getName(), e.getRole(), e.getShift(),
                                        e.getAssignedZone(), e.getDutyStatus());
                            }
                        }
                        break;
                    case 2: {
                        String id = readNonBlankInput("Enter Employee ID: ");
                        int index = findEmployeeIndexById(id);
                        if (index == -1) {
                            System.out.println("Employee not found.");
                        } else {
                            Employee e = employees[index];
                            e.setShift(readOptionalInput("New Shift", e.getShift()));
                            e.setAssignedZone(readOptionalInput("New Assigned Zone", e.getAssignedZone()));
                            e.setDutyStatus(readOptionalInput("New Duty Status", e.getDutyStatus()));
                            System.out.println("Schedule updated for " + e.getName() + ".");
                        }
                        break;
                    }
                    case 3:
                        return;
                    default:
                        System.out.println("Invalid option.");
                        break;
                }
            } catch (IllegalArgumentException ex) {
                System.out.println("Error: " + ex.getMessage());
            }
        }
    }

    private static boolean removeEmployeeById(String id) {
        int index = findEmployeeIndexById(id);
        if (index == -1) {
            return false;
        }
        for (int i = index; i < employeeCount - 1; i++) {
            employees[i] = employees[i + 1];
        }
        employees[employeeCount - 1] = null;
        employeeCount--;
        return true;
    }

    public static void handleMenuChoice(int choice) {
        switch (choice) {
            case 1:
                manageDinosaurs();
                break;
            case 2:
                manageEmployees();
                break;
            case 3:
                manageTickets();
                break;
            case 4:
                checkParkStatus();
                break;
            case 5:
                handleSpecialEvents();
                break;
            case 6:
                System.out.println("Exiting...");
                System.exit(0);
                break;
            default:
                System.out.println("Invalid choice. Please enter 1-6.");
                break;
        }
    }

    private static void manageDinosaurs() {
        while (true) {
            System.out.println("\n--- Manage Dinosaurs (Active: " + dinoCount + ") ---");
            System.out.println("1. Add Herbivore");
            System.out.println("2. Add Carnivore");
            System.out.println("3. Add Omnivore");
            System.out.println("4. Search Dinosaur");
            System.out.println("5. Edit Dinosaur by ID");
            System.out.println("6. Remove Dinosaur by ID");
            System.out.println("7. List & Track All Dinosaurs");
            System.out.println("8. Feed All Dinosaurs");
            System.out.println("9. Back to Main Menu");

            int subChoice = readIntInput("Choose an option: ");
            try {
                switch (subChoice) {
                    case 1: {
                        String id = readNonBlankInput("ID: ");
                        String name = readNonBlankInput("Name: ");
                        String species = readNonBlankInput("Species: ");
                        int age = readIntInput("Age: ");
                        String enclosure = readNonBlankInput("Enclosure: ");
                        String health = readNonBlankInput("Health Status: ");
                        String plants = readNonBlankInput("Preferred Plants: ");
                        if (addDinosaur(new HerbivoreDinosaur(id, name, species, age, enclosure, health, plants))) {
                            System.out.println("Herbivore added.");
                        }
                        break;
                    }
                    case 2: {
                        String id = readNonBlankInput("ID: ");
                        String name = readNonBlankInput("Name: ");
                        String species = readNonBlankInput("Species: ");
                        int age = readIntInput("Age: ");
                        String enclosure = readNonBlankInput("Enclosure: ");
                        String health = readNonBlankInput("Health Status: ");
                        String diet = readNonBlankInput("Diet Type: ");
                        if (addDinosaur(new CarnivoreDinosaur(id, name, species, age, enclosure, health, diet))) {
                            System.out.println("Carnivore added.");
                        }
                        break;
                    }
                    case 3: {
                        String id = readNonBlankInput("ID: ");
                        String name = readNonBlankInput("Name: ");
                        String species = readNonBlankInput("Species: ");
                        int age = readIntInput("Age: ");
                        String enclosure = readNonBlankInput("Enclosure: ");
                        String health = readNonBlankInput("Health Status: ");
                        String dietMix = readNonBlankInput("Omnivore Diet Mix: ");
                        if (addDinosaur(new OmnivoreDinosaur(id, name, species, age, enclosure, health, dietMix))) {
                            System.out.println("Omnivore added.");
                        }
                        break;
                    }
                    case 4:
                        searchDinosaurs();
                        break;
                    case 5: {
                        String id = readNonBlankInput("Enter Dinosaur ID to edit: ");
                        editDinosaurById(id);
                        break;
                    }
                    case 6: {
                        String id = readNonBlankInput("Enter ID to remove: ");
                        if (removeDinosaurById(id)) {
                            System.out.println("Dinosaur removed.");
                        } else {
                            System.out.println("Dinosaur not found.");
                        }
                        break;
                    }
                    case 7:
                        if (dinoCount == 0) {
                            System.out.println("No dinosaurs registered.");
                        } else {
                            for (int i = 0; i < dinoCount; i++) {
                                dinosaurs[i].displayProfile();
                                dinosaurs[i].trackStatus();
                            }
                        }
                        break;
                    case 8:
                        if (dinoCount == 0) {
                            System.out.println("No dinosaurs to feed.");
                        } else {
                            for (int i = 0; i < dinoCount; i++) {
                                dinosaurs[i].feed();
                            }
                        }
                        break;
                    case 9:
                        return;
                    default:
                        System.out.println("Invalid option.");
                        break;
                }
            } catch (IllegalArgumentException ex) {
                System.out.println("Error: " + ex.getMessage());
            }
        }
    }

    private static void manageEmployees() {
        while (true) {
            System.out.println("\n--- Manage Employees (Active: " + employeeCount + ") ---");
            System.out.println("1. Add Park Ranger");
            System.out.println("2. Add Janitor");
            System.out.println("3. Add Veterinarian");
            System.out.println("4. Add Tour Guide");
            System.out.println("5. Add Maintenance Worker");
            System.out.println("6. Add Security Personnel");
            System.out.println("7. Search Employee");
            System.out.println("8. Edit Employee by ID");
            System.out.println("9. Remove Employee by ID");
            System.out.println("10. Manage Employee Schedules");
            System.out.println("11. List & Run Duties");
            System.out.println("12. Back to Main Menu");

            int subChoice = readIntInput("Choose an option: ");
            try {
                switch (subChoice) {
                    case 1: {
                        String id = readNonBlankInput("ID: ");
                        String name = readNonBlankInput("Name: ");
                        String shift = readNonBlankInput("Shift: ");
                        String zone = readNonBlankInput("Assigned Zone: ");
                        String sector = readNonBlankInput("Patrol Sector: ");
                        if (addEmployee(new ParkRanger(id, name, shift, zone, sector))) {
                            System.out.println("Park Ranger added.");
                        }
                        break;
                    }
                    case 2: {
                        String id = readNonBlankInput("ID: ");
                        String name = readNonBlankInput("Name: ");
                        String shift = readNonBlankInput("Shift: ");
                        String zone = readNonBlankInput("Assigned Zone: ");
                        String focus = readNonBlankInput("Sanitation Focus: ");
                        if (addEmployee(new Janitor(id, name, shift, zone, focus))) {
                            System.out.println("Janitor added.");
                        }
                        break;
                    }
                    case 3: {
                        String id = readNonBlankInput("ID: ");
                        String name = readNonBlankInput("Name: ");
                        String shift = readNonBlankInput("Shift: ");
                        String zone = readNonBlankInput("Assigned Zone: ");
                        String specialty = readNonBlankInput("Medical Specialty: ");
                        if (addEmployee(new Veterinarian(id, name, shift, zone, specialty))) {
                            System.out.println("Veterinarian added.");
                        }
                        break;
                    }
                    case 4: {
                        String id = readNonBlankInput("ID: ");
                        String name = readNonBlankInput("Name: ");
                        String shift = readNonBlankInput("Shift: ");
                        String zone = readNonBlankInput("Assigned Zone: ");
                        String route = readNonBlankInput("Tour Route: ");
                        if (addEmployee(new TourGuide(id, name, shift, zone, route))) {
                            System.out.println("Tour Guide added.");
                        }
                        break;
                    }
                    case 5: {
                        String id = readNonBlankInput("ID: ");
                        String name = readNonBlankInput("Name: ");
                        String shift = readNonBlankInput("Shift: ");
                        String zone = readNonBlankInput("Assigned Zone: ");
                        String system = readNonBlankInput("Maintenance System: ");
                        if (addEmployee(new MaintenanceWorker(id, name, shift, zone, system))) {
                            System.out.println("Maintenance Worker added.");
                        }
                        break;
                    }
                    case 6: {
                        String id = readNonBlankInput("ID: ");
                        String name = readNonBlankInput("Name: ");
                        String shift = readNonBlankInput("Shift: ");
                        String zone = readNonBlankInput("Assigned Zone: ");
                        String clearance = readNonBlankInput("Security Clearance Level: ");
                        if (addEmployee(new SecurityPersonnel(id, name, shift, zone, clearance))) {
                            System.out.println("Security Personnel added.");
                        }
                        break;
                    }
                    case 7:
                        searchEmployees();
                        break;
                    case 8: {
                        String id = readNonBlankInput("Enter Employee ID to edit: ");
                        editEmployeeById(id);
                        break;
                    }
                    case 9: {
                        String id = readNonBlankInput("Enter ID to remove: ");
                        if (removeEmployeeById(id)) {
                            System.out.println("Employee removed.");
                        } else {
                            System.out.println("Employee not found.");
                        }
                        break;
                    }
                    case 10:
                        manageEmployeeSchedules();
                        break;
                    case 11:
                        if (employeeCount == 0) {
                            System.out.println("No employees registered.");
                        } else {
                            for (int i = 0; i < employeeCount; i++) {
                                employees[i].displayProfile();
                                employees[i].performDuty();
                            }
                        }
                        break;
                    case 12:
                        return;
                    default:
                        System.out.println("Invalid option.");
                        break;
                }
            } catch (IllegalArgumentException ex) {
                System.out.println("Error: " + ex.getMessage());
            }
        }
    }

    private static void manageTickets() {
        while (true) {
            int remainingCapacity = MAX_GUEST_CAPACITY - ticketsSold;
            System.out.println("\n--- Guest Admissions & Tickets ---");
            System.out.printf("Tickets Sold: %d / %d (Remaining: %d) | Revenue: $%.2f | Price: $%.2f%n",
                    ticketsSold, MAX_GUEST_CAPACITY, remainingCapacity, ticketRevenue, STANDARD_TICKET_PRICE);
            System.out.println("1. Sell Tickets");
            System.out.println("2. Refund / Cancel Tickets");
            System.out.println("3. Back to Main Menu");

            int choice = readIntInput("Choose an option: ");
            switch (choice) {
                case 1: {
                    int qty = readIntInput("How many tickets to sell? ");
                    if (qty <= 0) {
                        System.out.println("Ticket quantity must be positive.");
                    } else if (ticketsSold + qty > MAX_GUEST_CAPACITY) {
                        System.out.println("Cannot exceed daily park capacity (" + remainingCapacity + " remaining).");
                    } else {
                        ticketsSold += qty;
                        ticketRevenue = ticketsSold * STANDARD_TICKET_PRICE;
                        System.out.printf("Sold %d ticket(s). Total sold: %d | Revenue: $%.2f%n",
                                qty, ticketsSold, ticketRevenue);
                    }
                    break;
                }
                case 2: {
                    int qty = readIntInput("How many tickets to refund? ");
                    if (qty <= 0) {
                        System.out.println("Refund quantity must be positive.");
                    } else if (qty > ticketsSold) {
                        System.out.println("Cannot refund more tickets than sold (" + ticketsSold + ").");
                    } else {
                        ticketsSold -= qty;
                        ticketRevenue = ticketsSold * STANDARD_TICKET_PRICE;
                        System.out.printf("Refunded %d ticket(s). Total sold: %d | Revenue: $%.2f%n",
                                qty, ticketsSold, ticketRevenue);
                    }
                    break;
                }
                case 3:
                    return;
                default:
                    System.out.println("Invalid option.");
                    break;
            }
        }
    }

    private static void checkParkStatus() {
        int herbivores = 0;
        int carnivores = 0;
        int omnivores = 0;

        for (int i = 0; i < dinoCount; i++) {
            String cat = dinosaurs[i].getCategoryName();
            if ("Herbivore".equalsIgnoreCase(cat)) {
                herbivores++;
            } else if ("Carnivore".equalsIgnoreCase(cat)) {
                carnivores++;
            } else if ("Omnivore".equalsIgnoreCase(cat)) {
                omnivores++;
            }
        }

        System.out.println("\n=== Mesozoic Eden Park Status ===");
        System.out.printf("Dinosaurs: %d / %d (Herbivores: %d, Carnivores: %d, Omnivores: %d)%n",
                dinoCount, MAX_DINOSAURS, herbivores, carnivores, omnivores);
        System.out.printf("Employees: %d / %d | Guest Admissions: %d / %d ($%.2f)%n",
                employeeCount, MAX_EMPLOYEES, ticketsSold, MAX_GUEST_CAPACITY, ticketRevenue);

        if (dinoCount > 0) {
            System.out.println("\n-- Live Dinosaur Telemetry --");
            for (int i = 0; i < dinoCount; i++) {
                dinosaurs[i].trackStatus();
            }
        }

        if (employeeCount > 0) {
            System.out.println("\n-- Active Staff Assignments --");
            for (int i = 0; i < employeeCount; i++) {
                Employee e = employees[i];
                System.out.printf("  [%s] %s (%s) -> %s [%s shift, %s]%n",
                        e.getId(), e.getName(), e.getRole(), e.getAssignedZone(), e.getShift(), e.getDutyStatus());
            }
        }
    }

    private static void handleSpecialEvents() {
        System.out.println("\n--- Special Events Dispatch ---");
        System.out.println("1. Night Safari");
        System.out.println("2. Feeding Frenzy Showcase");
        System.out.println("3. Severe Weather Drill");
        System.out.println("4. Custom Event");

        int choice = readIntInput("Select an event to trigger: ");
        String eventName;
        switch (choice) {
            case 1:
                eventName = "Night Safari";
                break;
            case 2:
                eventName = "Feeding Frenzy Showcase";
                break;
            case 3:
                eventName = "Severe Weather Drill";
                break;
            case 4:
                eventName = readNonBlankInput("Enter custom event name: ");
                break;
            default:
                System.out.println("Invalid event selection.");
                return;
        }

        System.out.println("\n=== Triggering Event: " + eventName + " ===");
        for (int i = 0; i < dinoCount; i++) {
            dinosaurs[i].reactToSpecialEvent(eventName);
        }
        for (int i = 0; i < employeeCount; i++) {
            employees[i].handleSpecialEvent(eventName);
        }
    }
}