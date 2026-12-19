package chapter10;

import java.util.Scanner;

public class CarnivoreDinosaur extends Dinosaur {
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
    public String getCategoryName() {
        return "Carnivore";
    }

    @Override
    public void editSubclassDetails(Scanner input) {
        setDietType(Main.readOptionalInput("Diet Type", dietType));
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