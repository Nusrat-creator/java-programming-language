package chapter8;

import java.util.Arrays;
import java.util.Scanner;

public class project_ch8 {
    static Scanner scanner = new Scanner(System.in);

    public enum DietType {
        HERBIVORE,
        CARNIVORE,
        OMNIVORE
    }

    public static class Dinosaur {
        String name;
        int age;
        String species;
        DietType diet;

        Dinosaur(String name, int age, String species, DietType diet) {
            this.name = name;
            this.age = age;
            this.species = species;
            this.diet = diet;
        }
    }

    public static class Employee {
        private String name_employee;
        private int age_employee;
        private String years_of_experience;
        private String job_title;

        Employee(String name_employee, int age_employee, String years_of_experience, String job_title) {
            this.name_employee = name_employee;
            this.age_employee = age_employee;
            this.years_of_experience = years_of_experience;
            this.job_title = job_title;
        }

        public String getName_employee() {
            return name_employee;
        }

        public void setName_employee(String name_employee) {
            this.name_employee = name_employee;
        }

        public int getAge_employee() {
            return age_employee;
        }

        public void setAge_employee(int age_employee) {
            this.age_employee = age_employee;
        }

        public String getYears_of_experience() {
            return years_of_experience;
        }

        public void setYears_of_experience(String years_of_experience) {
            this.years_of_experience = years_of_experience;
        }

        public String getJob_title() {
            return job_title;
        }

        public void setJob_title(String job_title) {
            this.job_title = job_title;
        }
    }

    public static class Food {
        String food_name;
        int nutritional_value_kcl;
        double cost;

        Food(String food_name, int nutritional_value_kcl, double cost) {
            this.food_name = food_name;
            this.nutritional_value_kcl = nutritional_value_kcl;
            this.cost = cost;
        }
    }

    public static class Ticket {
        double price;
        String visitor_name;
        String visit_date;

        Ticket(double price, String visitor_name, String visit_date) {
            this.price = price;
            this.visitor_name = visitor_name;
            this.visit_date = visit_date;
        }
    }

    public static class Enclosure {
        String enclosure_name;
        int capacity;
        Dinosaur[] dinosaurs;

        Enclosure(String enclosure_name, int capacity) {
            this.enclosure_name = enclosure_name;
            this.capacity = capacity;
            this.dinosaurs = new Dinosaur[0];
        }

        public boolean addDinosaur(Dinosaur dino) {
            if (dino == null) {
                return false;
            }
            if (dinosaurs.length >= capacity) {
                System.out.println("Enclosure \"" + enclosure_name + "\" is full (max " + capacity + ").");
                return false;
            }
            dinosaurs = Arrays.copyOf(dinosaurs, dinosaurs.length + 1);
            dinosaurs[dinosaurs.length - 1] = dino;
            return true;
        }

        public boolean deleteDinosaur(int index) {
            if (index < 0 || index >= dinosaurs.length) {
                return false;
            }
            for (int i = index; i < dinosaurs.length - 1; i++) {
                dinosaurs[i] = dinosaurs[i + 1];
            }
            dinosaurs = Arrays.copyOf(dinosaurs, dinosaurs.length - 1);
            return true;
        }

        public void printDinosaurs() {
            System.out.println("Enclosure: " + enclosure_name + " (" + dinosaurs.length + "/" + capacity + ")");
            for (int i = 0; i < dinosaurs.length; i++) {
                Dinosaur dino = dinosaurs[i];
                System.out.println(
                        "  [" + i + "] " + dino.name + " (" + dino.species + ", " + dino.diet + "), age " + dino.age
                );
            }
        }
    }

    public static class Park {
        public static Dinosaur[] adddino(Dinosaur[] dinosaurs) {
            Dinosaur[] initial = {
                    new Dinosaur("Rex", 12, "Tyrannosaurus Rex", DietType.CARNIVORE),
                    new Dinosaur("Blue", 7, "Velociraptor", DietType.CARNIVORE),
                    new Dinosaur("Trike", 15, "Triceratops", DietType.HERBIVORE),
                    new Dinosaur("Steggy", 9, "Stegosaurus", DietType.HERBIVORE),
                    new Dinosaur("Longneck", 22, "Brachiosaurus", DietType.HERBIVORE),
                    new Dinosaur("Spiky", 6, "Ankylosaurus", DietType.HERBIVORE),
                    new Dinosaur("Ptera", 5, "Pteranodon", DietType.CARNIVORE),
                    new Dinosaur("Iggy", 11, "Iguanodon", DietType.HERBIVORE),
                    new Dinosaur("Parasol", 8, "Parasaurolophus", DietType.HERBIVORE),
                    new Dinosaur("Compy", 3, "Compsognathus", DietType.CARNIVORE)
            };
            Dinosaur[] updated = Arrays.copyOf(dinosaurs, dinosaurs.length + initial.length);
            System.arraycopy(initial, 0, updated, dinosaurs.length, initial.length);
            return updated;
        }

        public static Dinosaur[] addSingleDino(Dinosaur[] dinosaurs, Dinosaur dino) {
            Dinosaur[] updated = Arrays.copyOf(dinosaurs, dinosaurs.length + 1);
            updated[updated.length - 1] = dino;
            return updated;
        }

        public static void assignDinosaursBySizeAndSpecies(
                Dinosaur[] dinosaurs,
                Enclosure carnivorePen,
                Enclosure largeHerbivorePen,
                Enclosure smallMediumPen
        ) {
            for (Dinosaur dino : dinosaurs) {
                if (dino == null) {
                    continue;
                }
                String sp = dino.species.toLowerCase();

                if (dino.diet == DietType.CARNIVORE && !sp.contains("pteranodon")) {
                    carnivorePen.addDinosaur(dino);
                } else if (sp.contains("brachiosaurus") || sp.contains("triceratops")
                        || sp.contains("stegosaurus") || sp.contains("iguanodon")) {
                    largeHerbivorePen.addDinosaur(dino);
                } else {
                    smallMediumPen.addDinosaur(dino);
                }
            }
        }

        public static Employee[] addemployee(Employee[] employees) {
            Employee[] initial = {
                    new Employee("Alice Carter", 44, "12 years", "Park Director"),
                    new Employee("Marcus Vance", 39, "9 years", "Lead Veterinarian"),
                    new Employee("Elena Rostova", 34, "7 years", "Paleontologist"),
                    new Employee("Devon Brooks", 29, "5 years", "Enclosure Specialist"),
                    new Employee("Priya Nair", 36, "8 years", "Safety Coordinator"),
                    new Employee("Lucas Meyer", 31, "6 years", "Habitat Engineer"),
                    new Employee("Hannah Abbott", 23, "2 years", "Tour Guide"),
                    new Employee("Tariq Al-Mansoor", 41, "11 years", "Security Supervisor"),
                    new Employee("Chloe Bennett", 28, "4 years", "Nutritionist"),
                    new Employee("Mateo Silva", 26, "3 years", "Maintenance Technician")
            };
            Employee[] updated = Arrays.copyOf(employees, employees.length + initial.length);
            System.arraycopy(initial, 0, updated, employees.length, initial.length);
            return updated;
        }

        public static Employee[] addSingleEmployee(Employee[] employees, Employee emp) {
            Employee[] updated = Arrays.copyOf(employees, employees.length + 1);
            updated[updated.length - 1] = emp;
            return updated;
        }

        public static Food[] addfood(Food[] foods) {
            Food[] initial = {
                    new Food("Raw Beef", 2500, 45.50),
                    new Food("Giant Ferns", 1200, 18.00),
                    new Food("Cycad Leaves", 1450, 22.75),
                    new Food("Whole Goat", 3200, 65.00),
                    new Food("Pine Cones", 950, 12.40),
                    new Food("Fish Carcass", 1800, 30.25),
                    new Food("Wild Berries", 800, 15.60),
                    new Food("Bamboo Shoots", 1100, 19.90),
                    new Food("Chicken Quarter", 1650, 24.80),
                    new Food("Moss Bundle", 700, 10.50)
            };
            Food[] updated = Arrays.copyOf(foods, foods.length + initial.length);
            System.arraycopy(initial, 0, updated, foods.length, initial.length);
            return updated;
        }

        public static Food[] addSingleFood(Food[] foods, Food item) {
            Food[] updated = Arrays.copyOf(foods, foods.length + 1);
            updated[updated.length - 1] = item;
            return updated;
        }

        public static Ticket[] addticket(Ticket[] tickets) {
            Ticket[] initial = {
                    new Ticket(29.99, "Liam Vance", "2026-12-05"),
                    new Ticket(29.99, "Sophia Patel", "2026-12-05"),
                    new Ticket(19.99, "Noah Kim", "2026-12-06"),
                    new Ticket(49.99, "Emma Reyes", "2026-12-06"),
                    new Ticket(29.99, "Oliver Grant", "2026-12-07")
            };
            Ticket[] updated = Arrays.copyOf(tickets, tickets.length + initial.length);
            System.arraycopy(initial, 0, updated, tickets.length, initial.length);
            return updated;
        }

        public static Ticket[] addSingleTicket(Ticket[] tickets, Ticket ticket) {
            Ticket[] updated = Arrays.copyOf(tickets, tickets.length + 1);
            updated[updated.length - 1] = ticket;
            return updated;
        }

        public static Dinosaur[] deleteDino(Dinosaur[] dinosaurs, int index) {
            if (index < 0 || index >= dinosaurs.length) {
                System.out.println("Invalid dinosaur index.");
                return dinosaurs;
            }
            for (int i = index; i < dinosaurs.length - 1; i++) {
                dinosaurs[i] = dinosaurs[i + 1];
            }
            return Arrays.copyOf(dinosaurs, dinosaurs.length - 1);
        }

        public static Employee[] deleteEmployee(Employee[] employees, int index) {
            if (index < 0 || index >= employees.length) {
                System.out.println("Invalid employee index.");
                return employees;
            }
            for (int i = index; i < employees.length - 1; i++) {
                employees[i] = employees[i + 1];
            }
            return Arrays.copyOf(employees, employees.length - 1);
        }

        public static Food[] deleteFood(Food[] foods, int index) {
            if (index < 0 || index >= foods.length) {
                System.out.println("Invalid food index.");
                return foods;
            }
            for (int i = index; i < foods.length - 1; i++) {
                foods[i] = foods[i + 1];
            }
            return Arrays.copyOf(foods, foods.length - 1);
        }

        public static Ticket[] deleteTicket(Ticket[] tickets, int index) {
            if (index < 0 || index >= tickets.length) {
                System.out.println("Invalid ticket index.");
                return tickets;
            }
            for (int i = index; i < tickets.length - 1; i++) {
                tickets[i] = tickets[i + 1];
            }
            return Arrays.copyOf(tickets, tickets.length - 1);
        }
    }

    public static class App {
        public static void printDinosaurs(Dinosaur[] dinosaurs) {
            for (int i = 0; i < dinosaurs.length; i++) {
                Dinosaur dino = dinosaurs[i];
                if (dino != null) {
                    System.out.println(
                            "[" + i + "] " + dino.name + " (" + dino.species + ", " + dino.diet + "), age " + dino.age
                    );
                }
            }
        }

        public static void printEnclosures(Enclosure... enclosures) {
            for (Enclosure enc : enclosures) {
                if (enc != null) {
                    enc.printDinosaurs();
                }
            }
        }

        public static void printEmployees(Employee[] employees) {
            for (int i = 0; i < employees.length; i++) {
                Employee emp = employees[i];
                if (emp != null) {
                    System.out.println(
                            "[" + i + "] " + emp.getName_employee() + " - " + emp.getJob_title() +
                                    " (age " + emp.getAge_employee() + ", " + emp.getYears_of_experience() + ")"
                    );
                }
            }
        }

        public static void printFoods(Food[] foods) {
            for (int i = 0; i < foods.length; i++) {
                Food item = foods[i];
                if (item != null) {
                    System.out.println(
                            "[" + i + "] " + item.food_name + " - " + item.nutritional_value_kcl + " kcal ($" + item.cost + ")"
                    );
                }
            }
        }

        public static void printTickets(Ticket[] tickets) {
            for (int i = 0; i < tickets.length; i++) {
                Ticket ticket = tickets[i];
                if (ticket != null) {
                    System.out.println(
                            "[" + i + "] " + ticket.visitor_name + " - Date: " + ticket.visit_date + " ($" + ticket.price + ")"
                    );
                }
            }
        }

        public static void showMenu() {
            System.out.println("\n=== DINOSAUR PARK MAIN MENU ===");
            System.out.println("1. Print all dinosaurs");
            System.out.println("2. Print enclosures");
            System.out.println("3. Print all employees");
            System.out.println("4. Print all foods");
            System.out.println("5. Print all tickets");
            System.out.println("6. Add a new dinosaur");
            System.out.println("7. Delete a dinosaur by index");
            System.out.println("8. Add a new employee");
            System.out.println("9. Delete an employee by index");
            System.out.println("10. Add a new food item");
            System.out.println("11. Delete a food item by index");
            System.out.println("12. Add a new ticket");
            System.out.println("13. Delete a ticket by index");
            System.out.println("0. Exit");
            System.out.print("Choose an option: ");
        }
    }

    public static void main(String[] args) {
        Dinosaur[] dinosaurs = new Dinosaur[0];
        Employee[] employees = new Employee[0];
        Food[] foods = new Food[0];
        Ticket[] tickets = new Ticket[0];

        Enclosure carnivorePen = new Enclosure("Carnivore Paddock", 5);
        Enclosure largeHerbivorePen = new Enclosure("Large Herbivore Valley", 5);
        Enclosure smallMediumPen = new Enclosure("Aviary & Medium Zone", 5);

        dinosaurs = Park.adddino(dinosaurs);
        Park.assignDinosaursBySizeAndSpecies(dinosaurs, carnivorePen, largeHerbivorePen, smallMediumPen);
        employees = Park.addemployee(employees);
        foods = Park.addfood(foods);
        tickets = Park.addticket(tickets);

        boolean running = true;
        while (running) {
            App.showMenu();
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    App.printDinosaurs(dinosaurs);
                    break;
                case 2:
                    App.printEnclosures(carnivorePen, largeHerbivorePen, smallMediumPen);
                    break;
                case 3:
                    App.printEmployees(employees);
                    break;
                case 4:
                    App.printFoods(foods);
                    break;
                case 5:
                    App.printTickets(tickets);
                    break;
                case 6:
                    System.out.print("Name: ");
                    String dName = scanner.nextLine();
                    System.out.print("Age: ");
                    int dAge = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Species: ");
                    String dSpecies = scanner.nextLine();
                    System.out.print("Diet (HERBIVORE / CARNIVORE / OMNIVORE): ");
                    DietType diet = DietType.valueOf(scanner.nextLine().trim().toUpperCase());
                    Dinosaur newDino = new Dinosaur(dName, dAge, dSpecies, diet);
                    dinosaurs = Park.addSingleDino(dinosaurs, newDino);
                    Park.assignDinosaursBySizeAndSpecies(
                            new Dinosaur[]{newDino}, carnivorePen, largeHerbivorePen, smallMediumPen
                    );
                    break;
                case 7:
                    App.printDinosaurs(dinosaurs);
                    System.out.print("Index to delete: ");
                    int dIdx = scanner.nextInt();
                    scanner.nextLine();
                    dinosaurs = Park.deleteDino(dinosaurs, dIdx);
                    break;
                case 8:
                    System.out.print("Employee name: ");
                    String eName = scanner.nextLine();
                    System.out.print("Age: ");
                    int eAge = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Years of experience: ");
                    String exp = scanner.nextLine();
                    System.out.print("Job title: ");
                    String title = scanner.nextLine();
                    employees = Park.addSingleEmployee(
                            employees, new Employee(eName, eAge, exp, title)
                    );
                    break;
                case 9:
                    App.printEmployees(employees);
                    System.out.print("Index to delete: ");
                    int eIdx = scanner.nextInt();
                    scanner.nextLine();
                    employees = Park.deleteEmployee(employees, eIdx);
                    break;
                case 10:
                    System.out.print("Food name: ");
                    String fName = scanner.nextLine();
                    System.out.print("Nutritional value (kcal): ");
                    int kcal = scanner.nextInt();
                    System.out.print("Cost: ");
                    double cost = scanner.nextDouble();
                    scanner.nextLine();
                    foods = Park.addSingleFood(foods, new Food(fName, kcal, cost));
                    break;
                case 11:
                    App.printFoods(foods);
                    System.out.print("Index to delete: ");
                    int fIdx = scanner.nextInt();
                    scanner.nextLine();
                    foods = Park.deleteFood(foods, fIdx);
                    break;
                case 12:
                    System.out.print("Visitor name: ");
                    String vName = scanner.nextLine();
                    System.out.print("Visit date (YYYY-MM-DD): ");
                    String date = scanner.nextLine();
                    System.out.print("Price: ");
                    double price = scanner.nextDouble();
                    scanner.nextLine();
                    tickets = Park.addSingleTicket(tickets, new Ticket(price, vName, date));
                    break;
                case 13:
                    App.printTickets(tickets);
                    System.out.print("Index to delete: ");
                    int tIdx = scanner.nextInt();
                    scanner.nextLine();
                    tickets = Park.deleteTicket(tickets, tIdx);
                    break;
                case 0:
                    running = false;
                    System.out.println("Exiting program...");
                    break;
                default:
                    System.out.println("Invalid option. Try again.");
                    break;
            }
        }
    }
}