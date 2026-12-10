package chapter9;

import java.util.Scanner;

public class Main {
    private static final int MAX_DINOSAURS = 50;
    private static final int MAX_EMPLOYEES = 50;

    private static final Scanner scanner = new Scanner(System.in);
    private static final Dinosaur[] dinosaurs = new Dinosaur[MAX_DINOSAURS];
    private static int dinoCount = 0;

    private static final Employee[] employees = new Employee[MAX_EMPLOYEES];
    private static int employeeCount = 0;

    private static int ticketsSold = 0;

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

        addEmployee(new ParkRanger("E-201", "Owen", "Morning", "Valley Paddock", "North Fence"));
        addEmployee(new Janitor("E-202", "Sam", "Day", "Visitor Plaza", "Pathway & habitat cleanup"));
        addEmployee(new Veterinarian("E-203", "Ellie", "Full Day", "Medical Bay", "Reptile & dinosaur care"));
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
        String query = readNonBlankInput("Enter dinosaur ID or name to search: ");
        boolean found = false;
        for (int i = 0; i < dinoCount; i++) {
            Dinosaur d = dinosaurs[i];
            if (d.getId().equalsIgnoreCase(query) || d.getName().toLowerCase().contains(query.toLowerCase())) {
                d.displayProfile();
                found = true;
            }
        }
        if (!found) {
            System.out.println("No matching dinosaur found for \"" + query + "\".");
        }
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
        String query = readNonBlankInput("Enter employee ID, name, or role to search: ");
        boolean found = false;
        for (int i = 0; i < employeeCount; i++) {
            Employee e = employees[i];
            String lower = query.toLowerCase();
            if (e.getId().equalsIgnoreCase(query)
                    || e.getName().toLowerCase().contains(lower)
                    || e.getRole().toLowerCase().contains(lower)) {
                e.displayProfile();
                found = true;
            }
        }
        if (!found) {
            System.out.println("No matching employee found for \"" + query + "\".");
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
            System.out.println("3. Search Dinosaur");
            System.out.println("4. Remove Dinosaur by ID");
            System.out.println("5. List & Track All Dinosaurs");
            System.out.println("6. Back to Main Menu");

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
                    case 3:
                        searchDinosaurs();
                        break;
                    case 4: {
                        String id = readNonBlankInput("Enter ID to remove: ");
                        if (removeDinosaurById(id)) {
                            System.out.println("Dinosaur removed.");
                        } else {
                            System.out.println("Dinosaur not found.");
                        }
                        break;
                    }
                    case 5:
                        for (int i = 0; i < dinoCount; i++) {
                            dinosaurs[i].displayProfile();
                            dinosaurs[i].trackStatus();
                        }
                        break;
                    case 6:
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
            System.out.println("4. Search Employee");
            System.out.println("5. Remove Employee by ID");
            System.out.println("6. List & Run Duties");
            System.out.println("7. Back to Main Menu");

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
                    case 4:
                        searchEmployees();
                        break;
                    case 5: {
                        String id = readNonBlankInput("Enter ID to remove: ");
                        if (removeEmployeeById(id)) {
                            System.out.println("Employee removed.");
                        } else {
                            System.out.println("Employee not found.");
                        }
                        break;
                    }
                    case 6:
                        for (int i = 0; i < employeeCount; i++) {
                            employees[i].displayProfile();
                            employees[i].performDuty();
                        }
                        break;
                    case 7:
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
        System.out.println("[Manage Tickets] Tickets sold: " + ticketsSold);
    }

    private static void checkParkStatus() {
        System.out.println("[Park Status] Dinosaurs: " + dinoCount + " | Employees: " + employeeCount + " | Tickets: " + ticketsSold);
    }

    private static void handleSpecialEvents() {
        System.out.println("[Special Events] Ready to trigger event responses.");
    }

    protected static class Dinosaur {
        private String id;
        private String name;
        private String species;
        private int age;
        private String enclosure;
        private String healthStatus;
        private String currentActivity;

        public Dinosaur(String id, String name, String species, int age, String enclosure, String healthStatus) {
            setId(id);
            setName(name);
            setSpecies(species);
            setAge(age);
            setEnclosure(enclosure);
            setHealthStatus(healthStatus);
            setCurrentActivity("Idle");
        }

        public String getId() {
            return id;
        }

        private void setId(String id) {
            if (id == null || id.isBlank()) {
                throw new IllegalArgumentException("Dinosaur ID cannot be blank.");
            }
            this.id = id.trim();
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            if (name == null || name.isBlank()) {
                throw new IllegalArgumentException("Dinosaur name cannot be blank.");
            }
            this.name = name.trim();
        }

        public String getSpecies() {
            return species;
        }

        private void setSpecies(String species) {
            if (species == null || species.isBlank()) {
                throw new IllegalArgumentException("Species cannot be blank.");
            }
            this.species = species.trim();
        }

        public int getAge() {
            return age;
        }

        public void setAge(int age) {
            if (age < 0) {
                throw new IllegalArgumentException("Age cannot be negative.");
            }
            this.age = age;
        }

        public String getEnclosure() {
            return enclosure;
        }

        public void setEnclosure(String enclosure) {
            if (enclosure == null || enclosure.isBlank()) {
                throw new IllegalArgumentException("Enclosure cannot be blank.");
            }
            this.enclosure = enclosure.trim();
        }

        public String getHealthStatus() {
            return healthStatus;
        }

        public void setHealthStatus(String healthStatus) {
            if (healthStatus == null || healthStatus.isBlank()) {
                throw new IllegalArgumentException("Health status cannot be blank.");
            }
            this.healthStatus = healthStatus.trim();
        }

        public String getCurrentActivity() {
            return currentActivity;
        }

        public void setCurrentActivity(String currentActivity) {
            if (currentActivity == null || currentActivity.isBlank()) {
                throw new IllegalArgumentException("Activity cannot be blank.");
            }
            this.currentActivity = currentActivity.trim();
        }

        public void displayProfile() {
            System.out.printf("[%s] %s (%s) | Age: %d | Zone: %s | Health: %s | Activity: %s%n",
                    id, name, species, age, enclosure, healthStatus, currentActivity);
        }

        public void trackStatus() {
            System.out.println(name + " is currently in " + enclosure + " (" + currentActivity + ").");
        }

        public void feed() {
            System.out.println("Feeding " + name + " a standard diet.");
        }

        public void reactToSpecialEvent(String eventName) {
            System.out.println(name + " observes special event: " + eventName + ".");
        }
    }

    protected static class HerbivoreDinosaur extends Dinosaur {
        private String preferredPlants;

        public HerbivoreDinosaur(String id, String name, String species, int age,
                                 String enclosure, String healthStatus, String preferredPlants) {
            super(id, name, species, age, enclosure, healthStatus);
            setPreferredPlants(preferredPlants);
        }

        public String getPreferredPlants() {
            return preferredPlants;
        }

        public void setPreferredPlants(String preferredPlants) {
            if (preferredPlants == null || preferredPlants.isBlank()) {
                throw new IllegalArgumentException("Preferred plants cannot be blank.");
            }
            this.preferredPlants = preferredPlants.trim();
        }

        @Override
        public void displayProfile() {
            super.displayProfile();
            System.out.println("   Type: Herbivore | Preferred Plants: " + preferredPlants);
        }

        @Override
        public void trackStatus() {
            setCurrentActivity("Grazing peacefully");
            System.out.println("[Tracker] " + getName() + " is grazing on " + preferredPlants + " in " + getEnclosure() + ".");
        }

        @Override
        public void feed() {
            setCurrentActivity("Eating vegetation");
            System.out.println("[Care] Delivering fresh " + preferredPlants + " to " + getName() + " in " + getEnclosure() + ".");
        }

        @Override
        public void reactToSpecialEvent(String eventName) {
            System.out.println("[Event: " + eventName + "] " + getName() + " stays calm near the viewing perimeter.");
        }
    }

    protected static class CarnivoreDinosaur extends Dinosaur {
        private String dietType;

        public CarnivoreDinosaur(String id, String name, String species, int age,
                                 String enclosure, String healthStatus, String dietType) {
            super(id, name, species, age, enclosure, healthStatus);
            setDietType(dietType);
        }

        public String getDietType() {
            return dietType;
        }

        public void setDietType(String dietType) {
            if (dietType == null || dietType.isBlank()) {
                throw new IllegalArgumentException("Diet type cannot be blank.");
            }
            this.dietType = dietType.trim();
        }

        @Override
        public void displayProfile() {
            super.displayProfile();
            System.out.println("   Type: Carnivore | Diet: " + dietType);
        }

        @Override
        public void trackStatus() {
            setCurrentActivity("Patrolling territory");
            System.out.println("[Tracker] High-alert ping: " + getName() + " is patrolling " + getEnclosure() + ".");
        }

        @Override
        public void feed() {
            setCurrentActivity("Feeding");
            System.out.println("[Care] Secure gate protocol active before serving " + dietType + " to " + getName() + ".");
        }

        @Override
        public void reactToSpecialEvent(String eventName) {
            System.out.println("[Event: " + eventName + "] Double-locking perimeter gates around " + getName() + " (" + getEnclosure() + ").");
        }
    }

    protected static class Employee {
        private String id;
        private String name;
        private String role;
        private String shift;
        private String assignedZone;
        private String dutyStatus;

        public Employee(String id, String name, String role, String shift, String assignedZone) {
            setId(id);
            setName(name);
            setRole(role);
            setShift(shift);
            setAssignedZone(assignedZone);
            setDutyStatus("On Duty");
        }

        public String getId() {
            return id;
        }

        private void setId(String id) {
            if (id == null || id.isBlank()) {
                throw new IllegalArgumentException("Employee ID cannot be blank.");
            }
            this.id = id.trim();
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            if (name == null || name.isBlank()) {
                throw new IllegalArgumentException("Employee name cannot be blank.");
            }
            this.name = name.trim();
        }

        public String getRole() {
            return role;
        }

        private void setRole(String role) {
            if (role == null || role.isBlank()) {
                throw new IllegalArgumentException("Role cannot be blank.");
            }
            this.role = role.trim();
        }

        public String getShift() {
            return shift;
        }

        public void setShift(String shift) {
            if (shift == null || shift.isBlank()) {
                throw new IllegalArgumentException("Shift cannot be blank.");
            }
            this.shift = shift.trim();
        }

        public String getAssignedZone() {
            return assignedZone;
        }

        public void setAssignedZone(String assignedZone) {
            if (assignedZone == null || assignedZone.isBlank()) {
                throw new IllegalArgumentException("Assigned zone cannot be blank.");
            }
            this.assignedZone = assignedZone.trim();
        }

        public String getDutyStatus() {
            return dutyStatus;
        }

        public void setDutyStatus(String dutyStatus) {
            if (dutyStatus == null || dutyStatus.isBlank()) {
                throw new IllegalArgumentException("Duty status cannot be blank.");
            }
            this.dutyStatus = dutyStatus.trim();
        }

        public void displayProfile() {
            System.out.printf("[%s] %s (%s) | Shift: %s | Zone: %s | Status: %s%n",
                    id, name, role, shift, assignedZone, dutyStatus);
        }

        public void performDuty() {
            setDutyStatus("Working");
            System.out.println(name + " is carrying out duties in " + assignedZone + ".");
        }

        public void handleSpecialEvent(String eventName) {
            System.out.println(name + " assists with special event: " + eventName + ".");
        }
    }

    protected static class ParkRanger extends Employee {
        private String patrolSector;

        public ParkRanger(String id, String name, String shift, String assignedZone, String patrolSector) {
            super(id, name, "Park Ranger", shift, assignedZone);
            setPatrolSector(patrolSector);
        }

        public String getPatrolSector() {
            return patrolSector;
        }

        public void setPatrolSector(String patrolSector) {
            if (patrolSector == null || patrolSector.isBlank()) {
                throw new IllegalArgumentException("Patrol sector cannot be blank.");
            }
            this.patrolSector = patrolSector.trim();
        }

        @Override
        public void displayProfile() {
            super.displayProfile();
            System.out.println("   Specialty: Perimeter & Crowd Safety | Patrol Sector: " + patrolSector);
        }

        @Override
        public void performDuty() {
            setDutyStatus("Patrolling");
            System.out.println("[Ranger] " + getName() + " patrols " + patrolSector + " in " + getAssignedZone() + ".");
        }

        @Override
        public void handleSpecialEvent(String eventName) {
            System.out.println("[Event: " + eventName + "] Ranger " + getName() + " monitors guest safety barriers in " + getAssignedZone() + ".");
        }
    }

    protected static class Janitor extends Employee {
        private String sanitationFocus;

        public Janitor(String id, String name, String shift, String assignedZone, String sanitationFocus) {
            super(id, name, "Janitor", shift, assignedZone);
            setSanitationFocus(sanitationFocus);
        }

        public String getSanitationFocus() {
            return sanitationFocus;
        }

        public void setSanitationFocus(String sanitationFocus) {
            if (sanitationFocus == null || sanitationFocus.isBlank()) {
                throw new IllegalArgumentException("Sanitation focus cannot be blank.");
            }
            this.sanitationFocus = sanitationFocus.trim();
        }

        @Override
        public void displayProfile() {
            super.displayProfile();
            System.out.println("   Specialty: Sanitation & Cleanup | Focus: " + sanitationFocus);
        }

        @Override
        public void performDuty() {
            setDutyStatus("Cleaning");
            System.out.println("[Janitor] " + getName() + " handles " + sanitationFocus + " in " + getAssignedZone() + ".");
        }

        @Override
        public void handleSpecialEvent(String eventName) {
            System.out.println("[Event: " + eventName + "] Janitor " + getName() + " stages cleanup supplies in " + getAssignedZone() + ".");
        }
    }

    protected static class Veterinarian extends Employee {
        private String medicalSpecialty;

        public Veterinarian(String id, String name, String shift, String assignedZone, String medicalSpecialty) {
            super(id, name, "Veterinarian", shift, assignedZone);
            setMedicalSpecialty(medicalSpecialty);
        }

        public String getMedicalSpecialty() {
            return medicalSpecialty;
        }

        public void setMedicalSpecialty(String medicalSpecialty) {
            if (medicalSpecialty == null || medicalSpecialty.isBlank()) {
                throw new IllegalArgumentException("Medical specialty cannot be blank.");
            }
            this.medicalSpecialty = medicalSpecialty.trim();
        }

        @Override
        public void displayProfile() {
            super.displayProfile();
            System.out.println("   Specialty: Veterinary Care | Focus: " + medicalSpecialty);
        }

        @Override
        public void performDuty() {
            setDutyStatus("Conducting Checkups");
            System.out.println("[Vet] Dr. " + getName() + " performs " + medicalSpecialty + " checks in " + getAssignedZone() + ".");
        }

        @Override
        public void handleSpecialEvent(String eventName) {
            System.out.println("[Event: " + eventName + "] Vet " + getName() + " stands by for dinosaur stress/health monitoring in " + getAssignedZone() + ".");
        }
    }
}