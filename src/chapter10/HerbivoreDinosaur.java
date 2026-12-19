package chapter10;

import java.util.Scanner;

public class HerbivoreDinosaur extends Dinosaur {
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
    public String getCategoryName() {
        return "Herbivore";
    }

    @Override
    public void editSubclassDetails(Scanner input) {
        setPreferredPlants(Main.readOptionalInput("Preferred Plants", preferredPlants));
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