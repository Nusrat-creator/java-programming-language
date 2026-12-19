# Mesozoic Eden Park Manager

A menu-driven Java console application for managing a dinosaur park. It includes dinosaur records, employee schedules, ticket sales, park status reports, and special-event responses.

The project is designed as a beginner-friendly Java example of object-oriented programming.

## Features

- **Dinosaur management**
  - Add herbivores, carnivores, and omnivores.
  - Search, edit, remove, list, and track dinosaurs.
  - Feed every registered dinosaur.
- **Employee management**
  - Add park rangers, janitors, veterinarians, tour guides, maintenance workers, and security personnel.
  - Search, edit, remove, and schedule employees.
  - Run the daily duty list.
- **Ticket management**
  - Sell tickets at a standard price of $45.00.
  - Refund or cancel sold tickets.
  - Track ticket revenue and the 500-guest park capacity.
- **Park status**
  - View dinosaur, employee, and guest totals.
  - Check live dinosaur activity and staff assignments.
- **Special events**
  - Trigger a night safari, feeding showcase, weather drill, or custom event.
  - Show responses from both dinosaurs and employees.

## Requirements

- Java Development Kit (JDK) 11 or newer
- A terminal or command prompt
- Optionally, IntelliJ IDEA or another Java IDE

## Run the Application

### Using IntelliJ IDEA

1. Open the repository folder in IntelliJ IDEA.
2. Make sure the project SDK is JDK 11 or newer.
3. Open `chapter10/Main.java`.
4. Run the `main` method.

### Using the terminal

From the repository root, compile the Java source files into an `out` directory:

```powershell
javac -d out (Get-ChildItem -Recurse chapter10 -Filter *.java).FullName
```

Start the application:

```powershell
java -cp out chapter10.Main
```

You can then select options from the numbered console menu.

## Using the Menu

The main menu contains six sections:

| Option | Description |
|---|---|
| 1 | Manage dinosaur profiles and activities |
| 2 | Manage employees and work schedules |
| 3 | Sell or refund tickets |
| 4 | View a summary of the park |
| 5 | Trigger a predefined or custom special event |
| 6 | Exit the application |

The application starts with a small set of sample dinosaurs and employees, including Bella, Rexy, Owen, Ellie, and other staff members. Any new data is stored only while the program is running. Restarting the application restores the sample data.

## Project Structure

```text
chapter10/
  Main.java                    # Application entry point and console menus
  Dinosaur.java                # Base dinosaur model
  CarnivoreDinosaur.java       # Carnivore type
  HerbivoreDinosaur.java       # Herbivore type
  OmnivoreDinosaur.java        # Omnivore type
  Employee.java                # Base employee model
  ParkRanger.java              # Park ranger role
  Janitor.java                 # Janitor role
  Veterinarian.java            # Veterinarian role
  TourGuide.java               # Tour guide role
  MaintenanceWorker.java       # Maintenance worker role
  SecurityPersonnel.java       # Security role
  Feedable.java                # Feeding behavior
  Trackable.java               # Tracking behavior
  DutyWorker.java              # Duty behavior
  EventParticipant.java        # Special-event behavior
```

## Java Concepts Used

- Inheritance through the `Dinosaur` and `Employee` base classes
- Polymorphism through overridden methods
- Interfaces for feeding, tracking, duties, and event participation
- Encapsulation through private fields and validated setters
- Arrays for storing dinosaurs and employees
- Scanner input and menu-based control flow
- Input validation with clear error messages

## Limits

- Data is kept in memory; there is no database or file storage.
- Maximum capacity is 50 dinosaurs and 50 employees.
- Maximum daily guest capacity is 500 tickets.