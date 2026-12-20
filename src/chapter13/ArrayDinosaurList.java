package chapter13;
public class ArrayDinosaurList implements DinosaurList{
    private Dinosaur[] items = new Dinosaur[10];
    private int count = 0;


    @Override
    public void add(Dinosaur dino){
        if(count == items.length){
            Dinosaur[] bigger = new Dinosaur[items.length * 2];
            System.arraycopy(items, 0, bigger, 0, items.length);
            items = bigger;
        }
        items[count++] = dino;
    }

    @Override
    public Dinosaur get(int index){
        if(index < 0 || index>=count){
            throw new IndexOutOfBoundsException("Index exception error message " + index);
        }
        return items[index];
    }

    @Override
    public int size() {
        return count;
    }

    @Override
    public boolean remove(Dinosaur dino) {
        for (int i = 0; i < count; i++) {
            if (items[i].equals(dino)) {
                for (int j = i; j < count - 1; j++) {
                    items[j] = items[j + 1];
                }
                items[--count] = null;
                return true;
            }
        }
        return false;
    }

}
