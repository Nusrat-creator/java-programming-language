package chapter13;

public class Dinosaur {
    private String name;
    private Double weight;
    private int age;
    private String species;
    private int enclosureNumber;

    public Dinosaur(String name, Double weight, int age,String species,int enclosureNumber){
        this.name = name;
        this.weight = weight;
        this.age = age;
        this.species = species;
        this.enclosureNumber = enclosureNumber;
    }

    public String getName(){
        return this.name;
    }

    public String getSpecies(){
        return this.species;
    }

    public Double getWeight(){
        return this.weight;
    }

    public int getAge(){
        return this.age;
    }

    public int getEnclosureNumber(){
        return this.enclosureNumber;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setWeight(Double weight) {
        this.weight = weight;
    }

    public void setAge(int name) {
        this.age = age;
    }

    public void setSpecies(String species) {
        this.species = species;
    }

    public void setEnclosureNumber(int enclosureNumber) {
        if(enclosureNumber>0){
            this.enclosureNumber = enclosureNumber;
        }
    }

}
