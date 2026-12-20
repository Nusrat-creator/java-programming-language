package chapter13;

public interface DinosaurList {

    void add(Dinosaur dino);
    Dinosaur get(int index);
    int size();
    boolean remove(Dinosaur dino);

}
