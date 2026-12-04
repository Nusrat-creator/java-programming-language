package chapter8;

import java.util.Scanner;

public class summary_ch8 {
    Scanner scanner = new Scanner(System.in);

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
            this.dinosaurs = new Dinosaur[capacity];
        }

        public boolean addDinosaur(Dinosaur dino) {
            if (dino == null) {
                return false;
            }
            for (int i = 0; i < dinosaurs.length; i++) {
                if (dinosaurs[i] == null) {
                    dinosaurs[i] = dino;
                    return true;
                }
            }
            System.out.println("Enclosure \"" + enclosure_name + "\" is full (max " + capacity + ").");
            return false;
        }

        public boolean deleteDinosaur(int index) {
            if (index < 0 || index >= dinosaurs.length || dinosaurs[index] == null) {
                return false;
            }
            for (int i = index; i < dinosaurs.length - 1; i++) {
                dinosaurs[i] = dinosaurs[i + 1];
            }
            dinosaurs[dinosaurs.length - 1] = null;
            return true;
        }

        public void printDinosaurs() {
            System.out.println("Enclosure: " + enclosure_name + " (Capacity: " + capacity + ")");
            for (Dinosaur dino : dinosaurs) {
                if (dino != null) {
                    System.out.println(
                            "  " + dino.name + " (" + dino.species + ", " + dino.diet + "), age " + dino.age
                    );
                }
            }
        }
    }

    public static class Park {
        public static void adddino(Dinosaur[] dinosaurs) {
            dinosaurs[0] = new Dinosaur("Rex", 12, "Tyrannosaurus Rex", DietType.CARNIVORE);
            dinosaurs[1] = new Dinosaur("Blue", 7, "Velociraptor", DietType.CARNIVORE);
            dinosaurs[2] = new Dinosaur("Trike", 15, "Triceratops", DietType.HERBIVORE);
            dinosaurs[3] = new Dinosaur("Steggy", 9, "Stegosaurus", DietType.HERBIVORE);
            dinosaurs[4] = new Dinosaur("Longneck", 22, "Brachiosaurus", DietType.HERBIVORE);
            dinosaurs[5] = new Dinosaur("Spiky", 6, "Ankylosaurus", DietType.HERBIVORE);
            dinosaurs[6] = new Dinosaur("Ptera", 5, "Pteranodon", DietType.CARNIVORE);
            dinosaurs[7] = new Dinosaur("Iggy", 11, "Iguanodon", DietType.HERBIVORE);
            dinosaurs[8] = new Dinosaur("Parasol", 8, "Parasaurolophus", DietType.HERBIVORE);
            dinosaurs[9] = new Dinosaur("Compy", 3, "Compsognathus", DietType.CARNIVORE);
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

        public static void addemployee(Employee[] employees) {
            employees[0] = new Employee("Alice Carter", 44, "12 years", "Park Director");
            employees[1] = new Employee("Marcus Vance", 39, "9 years", "Lead Veterinarian");
            employees[2] = new Employee("Elena Rostova", 34, "7 years", "Paleontologist");
            employees[3] = new Employee("Devon Brooks", 29, "5 years", "Enclosure Specialist");
            employees[4] = new Employee("Priya Nair", 36, "8 years", "Safety Coordinator");
            employees[5] = new Employee("Lucas Meyer", 31, "6 years", "Habitat Engineer");
            employees[6] = new Employee("Hannah Abbott", 23, "2 years", "Tour Guide");
            employees[7] = new Employee("Tariq Al-Mansoor", 41, "11 years", "Security Supervisor");
            employees[8] = new Employee("Chloe Bennett", 28, "4 years", "Nutritionist");
            employees[9] = new Employee("Mateo Silva", 26, "3 years", "Maintenance Technician");
        }

        public static void addfood(Food[] foods) {
            foods[0] = new Food("Raw Beef", 2500, 45.50);
            foods[1] = new Food("Giant Ferns", 1200, 18.00);
            foods[2] = new Food("Cycad Leaves", 1450, 22.75);
            foods[3] = new Food("Whole Goat", 3200, 65.00);
            foods[4] = new Food("Pine Cones", 950, 12.40);
            foods[5] = new Food("Fish Carcass", 1800, 30.25);
            foods[6] = new Food("Wild Berries", 800, 15.60);
            foods[7] = new Food("Bamboo Shoots", 1100, 19.90);
            foods[8] = new Food("Chicken Quarter", 1650, 24.80);
            foods[9] = new Food("Moss Bundle", 700, 10.50);
        }

        public static void addticket(Ticket[] tickets) {
            tickets[0] = new Ticket(29.99, "Liam Vance", "2026-12-05");
            tickets[1] = new Ticket(29.99, "Sophia Patel", "2026-12-05");
            tickets[2] = new Ticket(19.99, "Noah Kim", "2026-12-06");
            tickets[3] = new Ticket(49.99, "Emma Reyes", "2026-12-06");
            tickets[4] = new Ticket(29.99, "Oliver Grant", "2026-12-07");
        }

        public static boolean deleteDino(Dinosaur[] dinosaurs, int index) {
            if (index < 0 || index >= dinosaurs.length || dinosaurs[index] == null) {
                return false;
            }
            for (int i = index; i < dinosaurs.length - 1; i++) {
                dinosaurs[i] = dinosaurs[i + 1];
            }
            dinosaurs[dinosaurs.length - 1] = null;
            return true;
        }

        public static boolean deleteEmployee(Employee[] employees, int index) {
            if (index < 0 || index >= employees.length || employees[index] == null) {
                return false;
            }
            for (int i = index; i < employees.length - 1; i++) {
                employees[i] = employees[i + 1];
            }
            employees[employees.length - 1] = null;
            return true;
        }

        public static boolean deleteFood(Food[] foods, int index) {
            if (index < 0 || index >= foods.length || foods[index] == null) {
                return false;
            }
            for (int i = index; i < foods.length - 1; i++) {
                foods[i] = foods[i + 1];
            }
            foods[foods.length - 1] = null;
            return true;
        }

        public static boolean deleteTicket(Ticket[] tickets, int index) {
            if (index < 0 || index >= tickets.length || tickets[index] == null) {
                return false;
            }
            for (int i = index; i < tickets.length - 1; i++) {
                tickets[i] = tickets[i + 1];
            }
            tickets[tickets.length - 1] = null;
            return true;
        }
    }

    public static class App {
        public static void printDinosaurs(Dinosaur[] dinosaurs) {
            for (Dinosaur dino : dinosaurs) {
                if (dino != null) {
                    System.out.println(
                            dino.name + " (" + dino.species + ", " + dino.diet + "), age " + dino.age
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
            for (Employee emp : employees) {
                if (emp != null) {
                    System.out.println(
                            emp.getName_employee() + " - " + emp.getJob_title() +
                                    " (age " + emp.getAge_employee() + ", " + emp.getYears_of_experience() + ")"
                    );
                }
            }
        }

        public static void printFoods(Food[] foods) {
            for (Food item : foods) {
                if (item != null) {
                    System.out.println(
                            item.food_name + " - " + item.nutritional_value_kcl + " kcal ($" + item.cost + ")"
                    );
                }
            }
        }

        public static void printTickets(Ticket[] tickets) {
            for (Ticket ticket : tickets) {
                if (ticket != null) {
                    System.out.println(
                            ticket.visitor_name + " - Date: " + ticket.visit_date + " ($" + ticket.price + ")"
                    );
                }
            }
        }
    }

    public static void main(String[] args) {
        Dinosaur[] dinosaurs = new Dinosaur[10];
        Employee[] employees = new Employee[10];
        Food[] foods = new Food[10];
        Ticket[] tickets = new Ticket[10];

        Enclosure carnivorePen = new Enclosure("Carnivore Paddock", 3);
        Enclosure largeHerbivorePen = new Enclosure("Large Herbivore Valley", 4);
        Enclosure smallMediumPen = new Enclosure("Aviary & Medium Zone", 3);

        Park.adddino(dinosaurs);
        Park.assignDinosaursBySizeAndSpecies(dinosaurs, carnivorePen, largeHerbivorePen, smallMediumPen);
        Park.addemployee(employees);
        Park.addfood(foods);
        Park.addticket(tickets);

        System.out.println("--- Enclosures ---");
        App.printEnclosures(carnivorePen, largeHerbivorePen, smallMediumPen);

        System.out.println("--- Employees ---");
        App.printEmployees(employees);

        System.out.println("--- Foods ---");
        App.printFoods(foods);

        System.out.println("--- Tickets ---");
        App.printTickets(tickets);

        carnivorePen.deleteDinosaur(0);
        Park.deleteEmployee(employees, 0);
        Park.deleteFood(foods, 0);
        Park.deleteTicket(tickets, 0);

        System.out.println("--- Carnivore Paddock After Deleting Index 0 ---");
        carnivorePen.printDinosaurs();

        System.out.println("--- Employees After Deleting Index 0 ---");
        App.printEmployees(employees);

        System.out.println("--- Foods After Deleting Index 0 ---");
        App.printFoods(foods);

        System.out.println("--- Tickets After Deleting Index 0 ---");
        App.printTickets(tickets);
    }
}