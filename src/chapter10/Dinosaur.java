package chapter10;

import java.util.Scanner;

public abstract class Dinosaur implements Trackable, Feedable, EventParticipant {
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

    public abstract String getCategoryName();

    public abstract void editSubclassDetails(Scanner input);

    public void displayProfile() {
        System.out.printf("[%s] %s (%s) | Age: %d | Zone: %s | Health: %s | Activity: %s%n",
                id, name, species, age, enclosure, healthStatus, currentActivity);
    }

    @Override
    public void trackStatus() {
        System.out.println(name + " is currently in " + enclosure + " (" + currentActivity + ").");
    }

    @Override
    public void feed() {
        System.out.println("Feeding " + name + " a standard diet.");
    }

    @Override
    public void reactToSpecialEvent(String eventName) {
        System.out.println(name + " observes special event: " + eventName + ".");
    }
}