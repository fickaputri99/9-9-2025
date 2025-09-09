public class Car {
    int numDoors;
    boolean isElectric;

    public Car() {
        numDoors = 4;
        isElectric = false;

    }
    public Car(int numDoors , boolean isElectric) {
        this.numDoors = numDoors;
        this.isElectric = isElectric;
    }
    public void print(){
        System.out.println("numDoors: " + numDoors);
        System.out.println("isElectric: " + isElectric);
    }
}